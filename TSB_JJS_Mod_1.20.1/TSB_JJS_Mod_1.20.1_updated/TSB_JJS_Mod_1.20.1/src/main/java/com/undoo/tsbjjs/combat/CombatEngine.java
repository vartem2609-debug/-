package com.undoo.tsbjjs.combat;

import com.undoo.tsbjjs.character.CharacterDefinition;
import com.undoo.tsbjjs.character.CharacterRegistry;
import com.undoo.tsbjjs.character.PlayerCombatData;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class CombatEngine {
    private static final Map<UUID, Integer> COMBO_STEPS = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> LAST_M1_TICK = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> LAST_SPECIAL_TICK = new ConcurrentHashMap<>();

    private CombatEngine() {}

    public static void performM1(ServerPlayer player) {
        long now = player.serverLevel().getGameTime();
        UUID id = player.getUUID();
        long previous = LAST_M1_TICK.getOrDefault(id, -100L);
        if (now - previous < 4) return;

        int step = now - previous > 32 ? 1 : (COMBO_STEPS.getOrDefault(id, 0) % 4) + 1;
        LAST_M1_TICK.put(id, now);
        COMBO_STEPS.put(id, step);

        CharacterDefinition fighter = currentFighter(player);
        double speedFactor = isFastFighter(fighter.id()) ? 1.12D : 1.0D;
        double reach = (step == 4 ? 3.45D : 3.0D) * (isLongReachFighter(fighter.id()) ? 1.18D : 1.0D);
        double damage = fighter.m1Damage() * (step == 4 ? 1.8D : 1.0D);
        if (PlayerCombatData.isAwakened(id)) damage *= 1.25D;

        LivingEntity target = findTarget(player, reach, 0.30D);
        if (target == null) return;

        boolean hit = target.hurt(player.damageSources().playerAttack(player), (float) damage);
        if (!hit) return;

        Vec3 look = player.getLookAngle().normalize();
        double push = (step == 4 ? 1.15D : 0.28D) * speedFactor;
        target.push(look.x * push, step == 4 ? 0.30D : 0.06D, look.z * push);
        target.hurtMarked = true;

        if (step == 4) {
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 12, 1));
            impact(player.serverLevel(), target, true);
            player.serverLevel().playSound(null, target.blockPosition(), SoundEvents.PLAYER_ATTACK_KNOCKBACK,
                    SoundSource.PLAYERS, 0.85F, 0.85F);
        } else {
            impact(player.serverLevel(), target, false);
            player.serverLevel().playSound(null, target.blockPosition(), SoundEvents.PLAYER_ATTACK_STRONG,
                    SoundSource.PLAYERS, 0.65F, 0.9F + step * 0.04F);
        }
        PlayerCombatData.addAwakening(id, Math.max(2, (int) Math.ceil(damage * 1.4D)));
    }

    public static void performUppercut(ServerPlayer player) {
        if (!specialReady(player)) return;
        LivingEntity target = findTarget(player, 3.4D, 0.18D);
        if (target == null) return;
        double damage = currentFighter(player).m1Damage() * 1.65D;
        if (PlayerCombatData.isAwakened(player.getUUID())) damage *= 1.25D;
        if (!damage(player, target, damage, true)) return;
        target.setDeltaMovement(target.getDeltaMovement().multiply(0.35D, 1.0D, 0.35D));
        target.push(0.0D, 1.05D, 0.0D);
        target.hurtMarked = true;
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 16, 1));
        player.serverLevel().sendParticles(ParticleTypes.CRIT, target.getX(), target.getY() + 0.7D,
                target.getZ(), 18, 0.35D, 0.25D, 0.35D, 0.12D);
        player.serverLevel().playSound(null, target.blockPosition(), SoundEvents.PLAYER_ATTACK_KNOCKBACK,
                SoundSource.PLAYERS, 0.9F, 1.25F);
    }

    public static void performDownslam(ServerPlayer player) {
        if (!specialReady(player)) return;
        LivingEntity target = findTarget(player, 3.4D, 0.18D);
        if (target == null) return;
        double damage = currentFighter(player).m1Damage() * 1.8D;
        if (PlayerCombatData.isAwakened(player.getUUID())) damage *= 1.25D;
        if (!damage(player, target, damage, true)) return;
        target.setDeltaMovement(target.getDeltaMovement().multiply(0.25D, 0.0D, 0.25D));
        target.push(0.0D, -0.75D, 0.0D);
        target.hurtMarked = true;
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 24, 3));
        player.serverLevel().sendParticles(ParticleTypes.POOF, target.getX(), target.getY() + 0.1D,
                target.getZ(), 24, 0.55D, 0.12D, 0.55D, 0.08D);
        player.serverLevel().playSound(null, target.blockPosition(), SoundEvents.GENERIC_EXPLODE,
                SoundSource.PLAYERS, 0.55F, 1.35F);
    }

    private static boolean specialReady(ServerPlayer player) {
        UUID id = player.getUUID();
        long now = player.serverLevel().getGameTime();
        long last = LAST_SPECIAL_TICK.getOrDefault(id, -100L);
        if (now - last < 12L) return false;
        LAST_SPECIAL_TICK.put(id, now);
        return true;
    }

    public static void performAbility(ServerPlayer player, int ability) {
        if (ability < 1 || ability > 4) return;

        UUID id = player.getUUID();
        long now = player.serverLevel().getGameTime();
        long readyAt = PlayerCombatData.cooldownUntil(id, ability);
        if (now < readyAt) return;

        CharacterDefinition fighter = currentFighter(player);
        boolean awakened = PlayerCombatData.isAwakened(id);
        int[] baseCooldowns = {80, 120, 160, 220};
        int cooldown = baseCooldowns[ability - 1];
        if (awakened) cooldown = Math.max(45, cooldown - 25);
        PlayerCombatData.setCooldown(id, ability, now + cooldown);

        double scale = fighter.abilityDamageScale() * (awakened ? 1.28D : 1.0D);
        Vec3 look = player.getLookAngle().normalize();
        ServerLevel level = player.serverLevel();

        switch (combatStyle(fighter.id())) {
            case PSYCHIC -> psychicAbility(player, ability, scale);
            case RANGED -> rangedAbility(player, ability, scale, look);
            case SWORD -> swordAbility(player, ability, scale, look);
            case SPEED -> speedAbility(player, ability, scale, look);
            case HEAVY -> heavyAbility(player, ability, scale, look);
            case SUMMONER -> areaTechnique(player, ability, scale, 4.5D, 0.25D);
            case COUNTER -> counterStyle(player, ability, scale, look);
            case TECHNICAL -> technicalAbility(player, ability, scale, look);
            default -> standardAbility(player, ability, scale, look);
        }

        level.sendParticles(ParticleTypes.CRIT, player.getX(), player.getY() + 1.0D, player.getZ(),
                10 + ability * 3, 0.35D, 0.45D, 0.35D, 0.08D);
        level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP,
                SoundSource.PLAYERS, 0.75F, 0.75F + ability * 0.08F);
    }

    private static void standardAbility(ServerPlayer player, int ability, double scale, Vec3 look) {
        LivingEntity target = findTarget(player, ability == 3 ? 4.0D : 3.5D, 0.25D);
        switch (ability) {
            case 1 -> {
                player.push(look.x * 1.0D, 0.10D, look.z * 1.0D);
                player.hurtMarked = true;
                strike(player, target, 4.0D * scale, look, 0.65D, 0.12D, 0);
            }
            case 2 -> strike(player, target, 6.0D * scale, look, 0.18D, 0.88D, 1);
            case 3 -> strike(player, target, 7.0D * scale, look, 0.35D, -0.75D, 1);
            case 4 -> areaTechnique(player, ability, scale, 4.0D, 0.35D);
        }
    }

    private static void psychicAbility(ServerPlayer player, int ability, double scale) {
        List<LivingEntity> targets = targetsAround(player, ability == 4 ? 5.5D : 4.2D);
        for (LivingEntity target : targets) {
            Vec3 away = target.position().subtract(player.position()).normalize();
            if (ability == 1) {
                target.push(-away.x * 0.8D, 0.12D, -away.z * 0.8D);
                damage(player, target, 4.5D * scale, true);
            } else if (ability == 2) {
                target.push(away.x * 1.15D, 0.45D, away.z * 1.15D);
                damage(player, target, 5.0D * scale, true);
            } else if (ability == 3) {
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 55, 3));
                damage(player, target, 5.8D * scale, true);
            } else {
                target.push(away.x * 1.35D, 0.55D, away.z * 1.35D);
                damage(player, target, 7.5D * scale, true);
            }
        }
        if (targets.isEmpty() && ability == 1) {
            player.serverLevel().sendParticles(ParticleTypes.PORTAL,
                    player.getX(), player.getY() + 1.0D, player.getZ(), 28, 1.0D, 0.8D, 1.0D, 0.25D);
        }
    }

    private static void rangedAbility(ServerPlayer player, int ability, double scale, Vec3 look) {
        double range = ability == 4 ? 14.0D : 10.0D;
        LivingEntity target = findTarget(player, range, 0.68D);
        player.serverLevel().sendParticles(ParticleTypes.FLAME,
                player.getX() + look.x * 1.0D, player.getY() + 1.0D, player.getZ() + look.z * 1.0D,
                18, 0.2D, 0.2D, 0.2D, 0.05D);
        if (target != null) {
            damage(player, target, (ability == 4 ? 9.0D : 5.0D + ability) * scale, true);
            target.push(look.x * (ability == 4 ? 1.2D : 0.55D), 0.2D, look.z * (ability == 4 ? 1.2D : 0.55D));
            target.hurtMarked = true;
        }
    }

    private static void swordAbility(ServerPlayer player, int ability, double scale, Vec3 look) {
        List<LivingEntity> targets = targetsInFront(player, ability == 4 ? 5.0D : 3.8D, 0.15D);
        int hitIndex = 0;
        for (LivingEntity target : targets) {
            damage(player, target, (ability == 4 ? 7.0D : 3.5D + ability) * scale, true);
            target.push(look.x * 0.45D, 0.10D + hitIndex * 0.03D, look.z * 0.45D);
            target.hurtMarked = true;
            hitIndex++;
        }
        player.serverLevel().sendParticles(ParticleTypes.SWEEP_ATTACK,
                player.getX() + look.x * 1.6D, player.getY() + 1.0D, player.getZ() + look.z * 1.6D,
                5 + ability * 2, 0.7D, 0.5D, 0.7D, 0.0D);
    }

    private static void speedAbility(ServerPlayer player, int ability, double scale, Vec3 look) {
        player.push(look.x * (ability == 4 ? 1.7D : 1.25D), 0.08D, look.z * (ability == 4 ? 1.7D : 1.25D));
        player.hurtMarked = true;
        LivingEntity target = findTarget(player, ability == 4 ? 5.0D : 3.8D, 0.15D);
        strike(player, target, (ability == 4 ? 8.0D : 4.0D + ability) * scale,
                look, 0.85D, 0.18D, ability == 4 ? 1 : 0);
        player.serverLevel().sendParticles(ParticleTypes.CLOUD,
                player.getX(), player.getY() + 0.4D, player.getZ(), 18, 0.35D, 0.2D, 0.35D, 0.08D);
    }

    private static void heavyAbility(ServerPlayer player, int ability, double scale, Vec3 look) {
        if (ability == 1) {
            LivingEntity target = findTarget(player, 4.0D, 0.1D);
            strike(player, target, 6.0D * scale, look, 0.35D, 0.25D, 1);
        } else {
            areaTechnique(player, ability, scale * 1.12D, ability == 4 ? 5.5D : 4.2D, 0.75D);
        }
        player.serverLevel().sendParticles(ParticleTypes.POOF,
                player.getX(), player.getY() + 0.1D, player.getZ(), 22, 0.75D, 0.12D, 0.75D, 0.08D);
    }

    private static void counterStyle(ServerPlayer player, int ability, double scale, Vec3 look) {
        LivingEntity target = findTarget(player, 3.8D, 0.15D);
        if (target != null) {
            if (ability == 1 || ability == 4) {
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 35, 2));
                damage(player, target, (ability == 4 ? 9.0D : 5.0D) * scale, true);
                target.push(look.x * 0.9D, 0.2D, look.z * 0.9D);
                target.hurtMarked = true;
            } else {
                strike(player, target, 6.0D * scale, look, 0.25D, 0.9D, 1);
            }
        } else {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 25, 0));
        }
    }

    private static void technicalAbility(ServerPlayer player, int ability, double scale, Vec3 look) {
        LivingEntity target = findTarget(player, 5.0D, 0.2D);
        if (ability == 1) {
            player.push(look.x * 0.8D, 0.2D, look.z * 0.8D);
            strike(player, target, 4.5D * scale, look, 0.55D, 0.1D, 0);
        } else if (ability == 2) {
            if (target != null) target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0));
            strike(player, target, 5.5D * scale, look, 0.2D, 0.15D, 0);
        } else if (ability == 3) {
            strike(player, target, 6.5D * scale, look, 0.4D, -0.5D, 1);
        } else {
            areaTechnique(player, ability, scale, 4.5D, 0.4D);
        }
    }

    private static void areaTechnique(ServerPlayer player, int ability, double scale, double radius, double lift) {
        for (LivingEntity target : targetsAround(player, radius)) {
            Vec3 away = target.position().subtract(player.position()).normalize();
            damage(player, target, (ability == 4 ? 8.0D : 5.5D + ability) * scale, true);
            target.push(away.x * 0.9D, lift, away.z * 0.9D);
            target.hurtMarked = true;
        }
        player.serverLevel().sendParticles(ParticleTypes.EXPLOSION,
                player.getX(), player.getY() + 0.8D, player.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        player.serverLevel().sendParticles(ParticleTypes.CRIT,
                player.getX(), player.getY() + 0.7D, player.getZ(), 30, radius / 2.5D, 0.3D, radius / 2.5D, 0.12D);
    }

    private static void strike(ServerPlayer player, LivingEntity target, double damage, Vec3 look,
                               double horizontalPush, double verticalPush, int stunLevel) {
        if (target == null) return;
        if (!damage(player, target, damage, true)) return;
        target.push(look.x * horizontalPush, verticalPush, look.z * horizontalPush);
        target.hurtMarked = true;
        if (stunLevel > 0) target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 22, stunLevel));
        impact(player.serverLevel(), target, stunLevel > 0);
    }

    private static boolean damage(ServerPlayer player, LivingEntity target, double amount, boolean chargeAwakening) {
        boolean hit = target.hurt(player.damageSources().playerAttack(player), (float) amount);
        if (hit && chargeAwakening) {
            PlayerCombatData.addAwakening(player.getUUID(), Math.max(1, (int) Math.ceil(amount * 1.5D)));
        }
        return hit;
    }

    private static List<LivingEntity> targetsAround(ServerPlayer player, double radius) {
        return player.serverLevel().getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(radius, 2.0D, radius),
                entity -> validTarget(player, entity));
    }

    private static List<LivingEntity> targetsInFront(ServerPlayer player, double reach, double dotMinimum) {
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getLookAngle().normalize();
        return player.serverLevel().getEntitiesOfClass(LivingEntity.class,
                        player.getBoundingBox().inflate(reach, 2.0D, reach),
                        entity -> validTarget(player, entity))
                .stream()
                .filter(entity -> {
                    Vec3 delta = entity.getBoundingBox().getCenter().subtract(eye);
                    return delta.length() <= reach + 0.8D && delta.lengthSqr() > 0.0D
                            && look.dot(delta.normalize()) > dotMinimum;
                })
                .sorted(Comparator.comparingDouble(entity -> entity.distanceToSqr(player)))
                .toList();
    }

    private static LivingEntity findTarget(ServerPlayer player, double reach, double dotMinimum) {
        return targetsInFront(player, reach, dotMinimum).stream().findFirst().orElse(null);
    }

    private static boolean validTarget(ServerPlayer player, LivingEntity entity) {
        if (entity == player || !entity.isAlive() || entity.isSpectator() || entity.isAlliedTo(player)) return false;
        if (entity instanceof ServerPlayer other && !player.canHarmPlayer(other)) return false;
        return true;
    }

    private static CharacterDefinition currentFighter(ServerPlayer player) {
        return CharacterRegistry.get(PlayerCombatData.getSelected(player.getUUID()));
    }

    private static boolean isFastFighter(String id) {
        return id.contains("ninja") || id.contains("speed") || id.contains("hunter") || id.contains("hei");
    }

    private static boolean isLongReachFighter(String id) {
        return id.contains("cyborg") || id.contains("psychic") || id.contains("ranged")
                || id.contains("blood") || id.contains("cannon") || id.contains("puppet");
    }

    private static Style combatStyle(String id) {
        if (id.contains("psychic") || id.contains("sky_bender") || id.contains("star_rage")) return Style.PSYCHIC;
        if (id.contains("cyborg") || id.contains("tech_prodigy") || id.contains("blood_manipulator")
                || id.contains("true_cannon") || id.contains("puppet_master") || id.contains("monkey_kid")) return Style.RANGED;
        if (id.contains("blade") || id.contains("sword") || id.contains("hired_hunter")) return Style.SWORD;
        if (id.contains("ninja") || id.contains("monster_hunter") || id.contains("hei")) return Style.SPEED;
        if (id.contains("brutal") || id.contains("mahoraga") || id.contains("strongest_hero")
                || id.contains("kj") || id.contains("true_cannon")) return Style.HEAVY;
        if (id.contains("ten_shadows") || id.contains("disaster_plants") || id.contains("crow_charmer")
                || id.contains("black_death") || id.contains("cursed_partners")) return Style.SUMMONER;
        if (id.contains("hero_hunter") || id.contains("defense_attorney") || id.contains("lucky_coward")
                || id.contains("salaryman")) return Style.COUNTER;
        if (id.startsWith("jjs_")) return Style.TECHNICAL;
        return Style.STANDARD;
    }

    private static void impact(ServerLevel level, LivingEntity target, boolean heavy) {
        level.sendParticles(heavy ? ParticleTypes.CRIT : ParticleTypes.DAMAGE_INDICATOR,
                target.getX(), target.getY() + target.getBbHeight() * 0.55D, target.getZ(),
                heavy ? 14 : 6, 0.25D, 0.3D, 0.25D, 0.08D);
    }

    private enum Style {
        STANDARD, PSYCHIC, RANGED, SWORD, SPEED, HEAVY, SUMMONER, COUNTER, TECHNICAL
    }
}
