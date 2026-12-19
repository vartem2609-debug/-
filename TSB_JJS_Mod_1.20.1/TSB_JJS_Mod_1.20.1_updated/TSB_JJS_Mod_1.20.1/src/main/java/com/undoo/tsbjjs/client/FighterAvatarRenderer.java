package com.undoo.tsbjjs.client;

import com.undoo.tsbjjs.TSBJJSMod;
import com.undoo.tsbjjs.entity.FighterAvatarEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FighterAvatarRenderer extends MobRenderer<FighterAvatarEntity, FighterAvatarModel> {
    private static final ResourceLocation FALLBACK =
            new ResourceLocation(TSBJJSMod.MOD_ID, "textures/entity/fighters/default.png");

    public FighterAvatarRenderer(EntityRendererProvider.Context context) {
        super(context, new FighterAvatarModel(context.bakeLayer(FighterAvatarModel.LAYER_LOCATION)), 0.45F);
    }

    @Override
    public ResourceLocation getTextureLocation(FighterAvatarEntity entity) {
        ResourceLocation texture = new ResourceLocation(TSBJJSMod.MOD_ID,
                "textures/entity/fighters/" + entity.getCharacterId() + ".png");
        return Minecraft.getInstance().getResourceManager().getResource(texture).isPresent()
                ? texture : FALLBACK;
    }
}
