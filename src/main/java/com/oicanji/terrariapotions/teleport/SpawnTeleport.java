package com.oicanji.terrariapotions.teleport;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

public final class SpawnTeleport {
    private SpawnTeleport() {}

    public static void toSpawn(ServerPlayer player) {
        player.stopRiding();
        DimensionTransition transition = player.findRespawnPositionAndUseSpawnBlock(true, DimensionTransition.DO_NOTHING);
        Vec3 pos = transition.pos();
        player.teleportTo(transition.newLevel(), pos.x, pos.y, pos.z, transition.yRot(), transition.xRot());
        player.setDeltaMovement(Vec3.ZERO);
        player.resetFallDistance();
        player.level().playSound(null, pos.x, pos.y, pos.z, SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
    }
}
