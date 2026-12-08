package com.oicanji.terrariapotions.loot;

import com.mojang.serialization.MapCodec;
import com.oicanji.terrariapotions.TerrariaPotions;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class TPLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, TerrariaPotions.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<ChestPotionModifier>> CHEST_POTION =
            SERIALIZERS.register("chest_potion", () -> ChestPotionModifier.CODEC);

    private TPLootModifiers() {}
}
