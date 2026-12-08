package com.oicanji.terrariapotions;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TPTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TerrariaPotions.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.terrariapotions"))
            .icon(() -> new ItemStack(TPItems.TELEPORTATION_POTION.get()))
            .displayItems((params, output) -> {
                output.accept(TPItems.TELEPORTATION_POTION.get());
                output.accept(TPItems.WORMHOLE_POTION.get());
            })
            .build());

    private TPTabs() {}
}
