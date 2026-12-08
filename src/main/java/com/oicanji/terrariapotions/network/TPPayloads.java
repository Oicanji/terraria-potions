package com.oicanji.terrariapotions.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class TPPayloads {
    private TPPayloads() {}

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(OpenWormholePayload.TYPE, OpenWormholePayload.STREAM_CODEC, OpenWormholePayload::handle);
        registrar.playToServer(ChooseWormholePayload.TYPE, ChooseWormholePayload.STREAM_CODEC, ChooseWormholePayload::handle);
    }
}
