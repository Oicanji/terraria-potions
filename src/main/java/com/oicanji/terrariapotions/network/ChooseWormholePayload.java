package com.oicanji.terrariapotions.network;

import com.oicanji.terrariapotions.TerrariaPotions;
import com.oicanji.terrariapotions.teleport.WormholeTeleport;
import java.util.UUID;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ChooseWormholePayload(UUID target) implements CustomPacketPayload {
    public static final Type<ChooseWormholePayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(TerrariaPotions.MOD_ID, "choose_wormhole"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ChooseWormholePayload> STREAM_CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, ChooseWormholePayload::target,
            ChooseWormholePayload::new);

    public static void handle(ChooseWormholePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                WormholeTeleport.teleport(player, payload.target());
            }
        });
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
