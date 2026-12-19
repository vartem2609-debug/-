package com.undoo.tsbjjs.network;

import com.undoo.tsbjjs.character.PlayerCombatData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public record CharacterSelectPacket(String characterId) {
    public static void encode(CharacterSelectPacket packet, FriendlyByteBuf buffer) {
        buffer.writeUtf(packet.characterId(), 64);
    }

    public static CharacterSelectPacket decode(FriendlyByteBuf buffer) {
        return new CharacterSelectPacket(buffer.readUtf(64));
    }

    public static void handle(CharacterSelectPacket packet, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null) PlayerCombatData.select(player.getUUID(), packet.characterId());
        });
        context.setPacketHandled(true);
    }
}
