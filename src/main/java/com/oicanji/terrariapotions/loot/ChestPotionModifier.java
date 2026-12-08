package com.oicanji.terrariapotions.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

public class ChestPotionModifier extends LootModifier {
    public static final MapCodec<ChestPotionModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).and(instance.group(
                    Entry.CODEC.listOf().fieldOf("entries").forGetter(modifier -> modifier.entries),
                    ResourceLocation.CODEC.listOf().fieldOf("tables").forGetter(modifier -> List.copyOf(modifier.tables))
            )).apply(instance, ChestPotionModifier::new));

    private final List<Entry> entries;
    private final Set<ResourceLocation> tables;

    public ChestPotionModifier(LootItemCondition[] conditions, List<Entry> entries, List<ResourceLocation> tables) {
        super(conditions);
        this.entries = List.copyOf(entries);
        this.tables = Set.copyOf(tables);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (!this.tables.contains(context.getQueriedLootTableId())) {
            return generatedLoot;
        }
        for (Entry entry : this.entries) {
            if (entry.min() > entry.max() || context.getRandom().nextFloat() >= entry.chance()) {
                continue;
            }
            int count = entry.min() + context.getRandom().nextInt(entry.max() - entry.min() + 1);
            generatedLoot.add(new ItemStack(entry.item(), count));
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    public record Entry(Item item, float chance, int min, int max) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(Entry::item),
                Codec.FLOAT.fieldOf("chance").forGetter(Entry::chance),
                Codec.INT.fieldOf("min").forGetter(Entry::min),
                Codec.INT.fieldOf("max").forGetter(Entry::max)
        ).apply(instance, Entry::new));
    }
}
