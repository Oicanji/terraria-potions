package com.oicanji.terrariapotions.trade;

import com.oicanji.terrariapotions.TPItems;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;

public final class ClericTrades {
    private ClericTrades() {}

    public static void onTrades(VillagerTradesEvent event) {
        if (event.getType() != VillagerProfession.CLERIC) {
            return;
        }
        var novice = event.getTrades().get(1);
        if (novice == null) {
            return;
        }
        novice.add((trader, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, 2), new ItemStack(TPItems.TELEPORTATION_POTION.get()), 12, 2, 0.05F));
        novice.add((trader, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, 5), new ItemStack(TPItems.WORMHOLE_POTION.get()), 12, 5, 0.05F));
    }
}
