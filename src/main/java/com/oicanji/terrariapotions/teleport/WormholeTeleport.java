package com.oicanji.terrariapotions.teleport;

import com.oicanji.terrariapotions.TPItems;
import com.oicanji.terrariapotions.network.OpenWormholePayload;
import com.oicanji.terrariapotions.network.WormholePlayer;
import java.util.List;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public final class WormholeTeleport {
    private WormholeTeleport() {}

    public static void open(ServerPlayer player) {
        List<WormholePlayer> others = player.server.getPlayerList().getPlayers().stream()
                .filter(other -> !other.getUUID().equals(player.getUUID()))
                .map(other -> new WormholePlayer(other.getUUID(), other.getScoreboardName()))
                .toList();
        PacketDistributor.sendToPlayer(player, new OpenWormholePayload(others));
    }

    public static void teleport(ServerPlayer player, UUID targetId) {
        if (targetId.equals(player.getUUID())) {
            return;
        }
        ServerPlayer target = player.server.getPlayerList().getPlayer(targetId);
        if (target == null) {
            return;
        }
        if (!consume(player)) {
            return;
        }
        player.stopRiding();
        player.teleportTo(target.serverLevel(), target.getX(), target.getY(), target.getZ(), target.getYRot(), target.getXRot());
        player.setDeltaMovement(Vec3.ZERO);
        player.resetFallDistance();
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    private static boolean consume(ServerPlayer player) {
        for (InteractionHand hand : InteractionHand.values()) {
            ItemStack stack = player.getItemInHand(hand);
            if (stack.is(TPItems.WORMHOLE_POTION.get())) {
                stack.shrink(1);
                return true;
            }
        }
        Inventory inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.is(TPItems.WORMHOLE_POTION.get())) {
                stack.shrink(1);
                return true;
            }
        }
        return false;
    }
}
