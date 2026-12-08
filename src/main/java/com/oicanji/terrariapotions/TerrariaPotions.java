package com.oicanji.terrariapotions;

import com.oicanji.terrariapotions.loot.TPLootModifiers;
import com.oicanji.terrariapotions.network.TPPayloads;
import com.oicanji.terrariapotions.trade.ClericTrades;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(TerrariaPotions.MOD_ID)
public class TerrariaPotions {
    public static final String MOD_ID = "terrariapotions";

    public TerrariaPotions(IEventBus modBus) {
        TPItems.ITEMS.register(modBus);
        TPTabs.TABS.register(modBus);
        TPLootModifiers.SERIALIZERS.register(modBus);
        modBus.addListener(TPPayloads::register);
        NeoForge.EVENT_BUS.addListener(ClericTrades::onTrades);
    }
}
