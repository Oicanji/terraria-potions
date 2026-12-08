package com.oicanji.terrariapotions.network;

import com.oicanji.terrariapotions.TerrariaPotions;
import java.util.List;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record OpenWormholePayload(List<WormholePlayer> players) implements CustomPacketPayload {
    public static final Type<OpenWormholePayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(TerrariaPotions.MOD_ID, "open_wormhole"));
    private static final StreamCodec<RegistryFriendlyByteBuf, WormholePlayer> PLAYER_CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, WormholePlayer::id,
            ByteBufCodecs.STRING_UTF8, WormholePlayer::name,
            WormholePlayer::new);
    public static final StreamCodec<RegistryFriendlyByteBuf, OpenWormholePayload> STREAM_CODEC = StreamCodec.composite(
            PLAYER_CODEC.apply(ByteBufCodecs.list()), OpenWormholePayload::players,
            OpenWormholePayload::new);

    public static void handle(OpenWormholePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> WormholeClientHooks.open(payload.players()));
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
