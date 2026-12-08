package com.oicanji.terrariapotions.client;

import com.oicanji.terrariapotions.TerrariaPotions;
import com.oicanji.terrariapotions.network.WormholeClientHooks;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = TerrariaPotions.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class TPClient {
    private TPClient() {}

    @SubscribeEvent
    public static void setup(FMLClientSetupEvent event) {
        WormholeClientHooks.setOpener(players -> Minecraft.getInstance().setScreen(new WormholeScreen(players)));
    }
}
