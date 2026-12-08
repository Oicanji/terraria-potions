package com.oicanji.terrariapotions;

import com.oicanji.terrariapotions.item.TeleportationPotionItem;
import com.oicanji.terrariapotions.item.WormholePotionItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TPItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TerrariaPotions.MOD_ID);

    public static final DeferredItem<TeleportationPotionItem> TELEPORTATION_POTION = ITEMS.registerItem(
            "teleportation_potion", TeleportationPotionItem::new, new Item.Properties().stacksTo(64));
    public static final DeferredItem<WormholePotionItem> WORMHOLE_POTION = ITEMS.registerItem(
            "wormhole_potion", WormholePotionItem::new, new Item.Properties().stacksTo(64));

    private TPItems() {}
}
