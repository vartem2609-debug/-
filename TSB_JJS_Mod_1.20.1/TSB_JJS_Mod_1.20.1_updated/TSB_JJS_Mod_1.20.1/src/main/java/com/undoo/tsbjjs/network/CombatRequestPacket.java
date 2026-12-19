package com.undoo.tsbjjs.network;

import com.undoo.tsbjjs.combat.CombatAction;
import net.minecraft.network.FriendlyByteBuf;

public record CombatRequestPacket(CombatAction action, int abilityIndex) {
    public static void encode(CombatRequestPacket packet, FriendlyByteBuf buffer) {
        buffer.writeEnum(packet.action());
        buffer.writeVarInt(packet.abilityIndex());
    }

    public static CombatRequestPacket decode(FriendlyByteBuf buffer) {
        return new CombatRequestPacket(buffer.readEnum(CombatAction.class), buffer.readVarInt());
    }
}
