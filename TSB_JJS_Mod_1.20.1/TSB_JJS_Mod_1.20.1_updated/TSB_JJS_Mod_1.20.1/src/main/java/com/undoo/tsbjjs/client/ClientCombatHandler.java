package com.undoo.tsbjjs.client;

import com.undoo.tsbjjs.TSBJJSMod;
import com.undoo.tsbjjs.network.CombatNetwork;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TSBJJSMod.MOD_ID, value = Dist.CLIENT)
public final class ClientCombatHandler {
    private static int comboStep;

    private ClientCombatHandler() {}

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) return;

        if (CombatKeys.M1.consumeClick()) {
            comboStep = comboStep % 4 + 1;
            CombatNetwork.sendM1();
            CombatAnimationState.punch(minecraft.player.getUUID(), comboStep);
        }
        if (CombatKeys.UPPERCUT.consumeClick()) {
            CombatNetwork.sendUppercut();
            CombatAnimationState.punch(minecraft.player.getUUID(), 4);
        }
        if (CombatKeys.DOWNSLAM.consumeClick()) {
            CombatNetwork.sendDownslam();
            CombatAnimationState.punch(minecraft.player.getUUID(), 4);
        }
        if (CombatKeys.ABILITY_1.consumeClick()) {
            CombatNetwork.sendAbility(1);
            CombatAnimationState.ability(minecraft.player.getUUID(), 1);
        }
        if (CombatKeys.ABILITY_2.consumeClick()) {
            CombatNetwork.sendAbility(2);
            CombatAnimationState.ability(minecraft.player.getUUID(), 2);
        }
        if (CombatKeys.ABILITY_3.consumeClick()) {
            CombatNetwork.sendAbility(3);
            CombatAnimationState.ability(minecraft.player.getUUID(), 3);
        }
        if (CombatKeys.ABILITY_4.consumeClick()) {
            CombatNetwork.sendAbility(4);
            CombatAnimationState.ability(minecraft.player.getUUID(), 4);
        }
        if (CombatKeys.AWAKENING.consumeClick()) CombatNetwork.sendAwakening();
        if (CombatKeys.CHARACTER_MENU.consumeClick() && minecraft.screen == null) {
            minecraft.setScreen(new CharacterSelectScreen());
        }
    }
}
