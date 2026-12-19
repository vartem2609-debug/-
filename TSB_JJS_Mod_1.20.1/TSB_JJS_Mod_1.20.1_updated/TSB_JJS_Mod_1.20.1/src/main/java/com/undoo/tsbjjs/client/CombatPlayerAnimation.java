package com.undoo.tsbjjs.client;

import com.undoo.tsbjjs.TSBJJSMod;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TSBJJSMod.MOD_ID, value = Dist.CLIENT)
public final class CombatPlayerAnimation {
    private CombatPlayerAnimation() {}

    @SubscribeEvent
    public static void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) CombatAnimationState.tick();
    }

    @SubscribeEvent
    public static void renderPlayer(RenderPlayerEvent.Pre event) {
        AbstractClientPlayer player = event.getEntity();
        CombatAnimationState.Animation animation = CombatAnimationState.get(player.getUUID());
        if (animation == null) return;

        PlayerModel<AbstractClientPlayer> model = event.getRenderer().getModel();
        float progress = animation.progress(event.getPartialTick());
        float pulse = (float) Math.sin(progress * Math.PI);
        float recovery = (float) Math.sin(Math.min(1.0F, progress * 1.45F) * Math.PI);

        switch (animation.kind()) {
            case JAB -> {
                model.rightArm.xRot = -1.65F - pulse * 0.9F;
                model.body.yRot = -0.12F * pulse;
            }
            case CROSS -> {
                model.rightArm.xRot = -1.35F - pulse * 1.15F;
                model.rightArm.yRot = -0.18F * pulse;
                model.body.yRot = -0.28F * pulse;
            }
            case HOOK -> {
                model.rightArm.xRot = -1.05F - pulse * 0.65F;
                model.rightArm.zRot = -0.8F * pulse;
                model.body.yRot = -0.45F * pulse;
            }
            case UPPERCUT -> {
                model.rightArm.xRot = -2.6F + pulse * 0.55F;
                model.body.xRot = -0.18F * pulse;
            }
            case DASH -> {
                model.rightArm.xRot = -1.2F - pulse * 0.55F;
                model.leftArm.xRot = -1.0F + pulse * 0.4F;
                model.body.xRot = 0.28F * pulse;
            }
            case LAUNCH -> {
                model.rightArm.xRot = -2.1F + pulse * 0.4F;
                model.leftArm.xRot = -1.8F + pulse * 0.25F;
                model.body.xRot = -0.16F * pulse;
            }
            case SLAM -> {
                model.rightArm.xRot = -2.7F + pulse * 1.1F;
                model.leftArm.xRot = -2.5F + pulse * 0.9F;
                model.body.xRot = 0.35F * pulse;
            }
            case BURST -> {
                model.rightArm.xRot = -2.0F + recovery * 0.6F;
                model.leftArm.xRot = -2.0F + recovery * 0.6F;
                model.body.xRot = -0.12F * pulse;
            }
        }
    }
}
