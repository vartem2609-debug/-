package com.undoo.tsbjjs.network;

import com.undoo.tsbjjs.character.PlayerCombatData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public record AwakeningPacket() {
    public static void encode(AwakeningPacket packet, FriendlyByteBuf buffer) {}
    public static AwakeningPacket decode(FriendlyByteBuf buffer) {
        return new AwakeningPacket();
    }
    public static void handle(AwakeningPacket packet, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player != null && PlayerCombatData.activateAwakening(player.getUUID())) {
                player.displayClientMessage(net.minecraft.network.chat.Component.literal("AWAKENING!"), true);
                player.serverLevel().sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD,
                        player.getX(), player.getY() + 1.0D, player.getZ(), 45, 0.8D, 0.8D, 0.8D, 0.12D);
                player.serverLevel().playSound(null, player.blockPosition(),
                        net.minecraft.sounds.SoundEvents.BEACON_ACTIVATE,
                        net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 0.8F);
            }
        });
        context.setPacketHandled(true);
    }
}
