package com.undoo.tsbjjs;

import com.undoo.tsbjjs.entity.ModEntities;
import com.undoo.tsbjjs.network.CombatNetwork;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TSBJJSMod.MOD_ID)
public final class TSBJJSMod {
    public static final String MOD_ID = "tsb_jjs_mod";

    public TSBJJSMod() {
        ModEntities.ENTITY_TYPES.register(FMLJavaModLoadingContext.get().getModEventBus());
        CombatNetwork.register();
    }
}
