package com.undoo.tsbjjs.client;

import com.undoo.tsbjjs.TSBJJSMod;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = TSBJJSMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class CombatKeys {
    public static final KeyMapping M1 = new KeyMapping("key.tsb_jjs_mod.m1", GLFW.GLFW_KEY_R, "key.categories.tsb_jjs_mod");
    public static final KeyMapping UPPERCUT = new KeyMapping("key.tsb_jjs_mod.uppercut", GLFW.GLFW_KEY_Z, "key.categories.tsb_jjs_mod");
    public static final KeyMapping DOWNSLAM = new KeyMapping("key.tsb_jjs_mod.downslam", GLFW.GLFW_KEY_X, "key.categories.tsb_jjs_mod");
    public static final KeyMapping ABILITY_1 = new KeyMapping("key.tsb_jjs_mod.ability1", GLFW.GLFW_KEY_1, "key.categories.tsb_jjs_mod");
    public static final KeyMapping ABILITY_2 = new KeyMapping("key.tsb_jjs_mod.ability2", GLFW.GLFW_KEY_2, "key.categories.tsb_jjs_mod");
    public static final KeyMapping ABILITY_3 = new KeyMapping("key.tsb_jjs_mod.ability3", GLFW.GLFW_KEY_3, "key.categories.tsb_jjs_mod");
    public static final KeyMapping ABILITY_4 = new KeyMapping("key.tsb_jjs_mod.ability4", GLFW.GLFW_KEY_4, "key.categories.tsb_jjs_mod");
    public static final KeyMapping CHARACTER_MENU = new KeyMapping("key.tsb_jjs_mod.characters", GLFW.GLFW_KEY_V, "key.categories.tsb_jjs_mod");
    public static final KeyMapping AWAKENING = new KeyMapping("key.tsb_jjs_mod.awakening", GLFW.GLFW_KEY_G, "key.categories.tsb_jjs_mod");

    private CombatKeys() {}

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(M1);
        event.register(UPPERCUT);
        event.register(DOWNSLAM);
        event.register(ABILITY_1);
        event.register(ABILITY_2);
        event.register(ABILITY_3);
        event.register(ABILITY_4);
        event.register(CHARACTER_MENU);
        event.register(AWAKENING);
    }
}
