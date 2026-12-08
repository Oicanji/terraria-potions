package com.oicanji.terrariapotions.network;

import java.util.List;
import java.util.function.Consumer;

public final class WormholeClientHooks {
    private static Consumer<List<WormholePlayer>> opener = players -> {};

    private WormholeClientHooks() {}

    public static void open(List<WormholePlayer> players) {
        opener.accept(players);
    }

    public static void setOpener(Consumer<List<WormholePlayer>> opener) {
        WormholeClientHooks.opener = opener;
    }
}
