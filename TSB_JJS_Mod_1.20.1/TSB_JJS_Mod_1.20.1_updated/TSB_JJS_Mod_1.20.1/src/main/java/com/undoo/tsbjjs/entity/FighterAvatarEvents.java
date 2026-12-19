package com.undoo.tsbjjs.entity;

import com.undoo.tsbjjs.TSBJJSMod;
import com.undoo.tsbjjs.client.FighterAvatarModel;
import com.undoo.tsbjjs.client.FighterAvatarRenderer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TSBJJSMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class FighterAvatarEvents {
    private FighterAvatarEvents() {}

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        AttributeSupplier attributes = Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.65D)
                .build();
        event.put(ModEntities.FIGHTER_AVATAR.get(), attributes);
    }

    @Mod.EventBusSubscriber(modid = TSBJJSMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static final class ClientEvents {
        private ClientEvents() {}

        @SubscribeEvent
        public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
            event.registerLayerDefinition(FighterAvatarModel.LAYER_LOCATION, FighterAvatarModel::createBodyLayer);
        }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(ModEntities.FIGHTER_AVATAR.get(), FighterAvatarRenderer::new);
        }
    }
}
