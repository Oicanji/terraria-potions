package com.oicanji.terrariapotions.item;

import com.oicanji.terrariapotions.teleport.WormholeTeleport;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class WormholePotionItem extends DrinkItem {
    public WormholePotionItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof ServerPlayer player) {
            WormholeTeleport.open(player);
        }
        return stack;
    }
}
