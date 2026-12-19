package com.undoo.tsbjjs.entity;

import com.undoo.tsbjjs.TSBJJSMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TSBJJSMod.MOD_ID);

    public static final RegistryObject<EntityType<FighterAvatarEntity>> FIGHTER_AVATAR =
            ENTITY_TYPES.register("fighter_avatar", () -> EntityType.Builder
                    .of(FighterAvatarEntity::new, MobCategory.MISC)
                    .sized(0.68F, 1.92F)
                    .clientTrackingRange(10)
                    .updateInterval(2)
                    .build("fighter_avatar"));

    private ModEntities() {}
}
