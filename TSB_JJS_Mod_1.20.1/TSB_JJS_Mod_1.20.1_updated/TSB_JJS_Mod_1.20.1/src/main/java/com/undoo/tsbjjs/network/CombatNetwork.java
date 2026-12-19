package com.undoo.tsbjjs.network;

import com.undoo.tsbjjs.TSBJJSMod;
import com.undoo.tsbjjs.combat.CombatAction;
import com.undoo.tsbjjs.combat.CombatEngine;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public final class CombatNetwork {
    private static final String PROTOCOL = "2";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(TSBJJSMod.MOD_ID, "main"),
            () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals);
    private static boolean registered = false;

    private CombatNetwork() {}

    public static void register() {
        if (registered) return;
        registered = true;
        CHANNEL.registerMessage(0, CombatRequestPacket.class,
                CombatRequestPacket::encode, CombatRequestPacket::decode,
                (packet, contextSupplier) -> {
                    var context = contextSupplier.get();
                    context.enqueueWork(() -> {
                        ServerPlayer player = context.getSender();
                        if (player == null) return;
                        switch (packet.action()) {
                            case M1 -> CombatEngine.performM1(player);
                            case UPPERCUT -> CombatEngine.performUppercut(player);
                            case DOWNSLAM -> CombatEngine.performDownslam(player);
                            default -> CombatEngine.performAbility(player, packet.abilityIndex());
                        }
                    });
                    context.setPacketHandled(true);
                });
        CHANNEL.registerMessage(1, CharacterSelectPacket.class,
                CharacterSelectPacket::encode, CharacterSelectPacket::decode,
                CharacterSelectPacket::handle);
        CHANNEL.registerMessage(2, AwakeningPacket.class,
                AwakeningPacket::encode, AwakeningPacket::decode,
                AwakeningPacket::handle);
    }

    public static void sendM1() {
        CHANNEL.sendToServer(new CombatRequestPacket(CombatAction.M1, 0));
    }

    public static void sendUppercut() {
        CHANNEL.sendToServer(new CombatRequestPacket(CombatAction.UPPERCUT, 0));
    }

    public static void sendDownslam() {
        CHANNEL.sendToServer(new CombatRequestPacket(CombatAction.DOWNSLAM, 0));
    }

    public static void sendAbility(int index) {
        CHANNEL.sendToServer(new CombatRequestPacket(
                switch (index) {
                    case 1 -> CombatAction.ABILITY_1;
                    case 2 -> CombatAction.ABILITY_2;
                    case 3 -> CombatAction.ABILITY_3;
                    default -> CombatAction.ABILITY_4;
                }, index));
    }

    public static void sendCharacterSelection(String id) {
        CHANNEL.sendToServer(new CharacterSelectPacket(id));
    }

    public static void sendAwakening() {
        CHANNEL.sendToServer(new AwakeningPacket());
    }
}
