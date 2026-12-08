package com.oicanji.terrariapotions.item;

import com.oicanji.terrariapotions.teleport.SpawnTeleport;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TeleportationPotionItem extends DrinkItem {
    public TeleportationPotionItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof ServerPlayer player) {
            SpawnTeleport.toSpawn(player);
        }
        stack.shrink(1);
        return stack;
    }
}
