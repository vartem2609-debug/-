package com.undoo.tsbjjs.client;

import com.undoo.tsbjjs.TSBJJSMod;
import com.undoo.tsbjjs.character.CharacterDefinition;
import com.undoo.tsbjjs.character.CharacterRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TSBJJSMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class CombatHud {
    private static final IGuiOverlay OVERLAY = CombatHud::render;

    private CombatHud() {}

    @SubscribeEvent
    public static void registerOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("combat_hud", OVERLAY);
    }

    private static void render(ForgeGui gui, GuiGraphics graphics, float partialTick, int screenWidth, int screenHeight) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.options.hideGui) return;

        CharacterDefinition fighter = CharacterRegistry.get(ClientFighterState.selectedId());
        int x = screenWidth / 2 - 126;
        int y = screenHeight - 58;
        graphics.fill(x, y, x + 252, y + 49, 0xC0101018);
        graphics.drawString(minecraft.font, fighter.name(), x + 8, y + 5, 0xFFFFD56A, false);
        graphics.drawString(minecraft.font, "[R] M1   [1] [2] [3] [4] Skills   [V] Fighters   [G] Awakening",
                x + 8, y + 19, 0xFFFFFFFF, false);
        graphics.drawString(minecraft.font, fighter.abilities()[0] + "  |  " + fighter.abilities()[1],
                x + 8, y + 34, 0xFF9FC8FF, false);
    }
}
