package com.limehcik.morphaligner;

import net.blockomorph.utils.PlayerAccessor;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.Component;

public class MorphAlignerServer {

    public static void processAlignRequest(ServerPlayer player) {
        if (player instanceof PlayerAccessor pl && pl.isFullActive()) {

            double targetX = Mth.floor(player.getX()) + 0.5;
            double targetY = player.getY();
            double targetZ = Mth.floor(player.getZ()) + 0.5;

            player.teleportTo(targetX, targetY, targetZ);

            player.displayClientMessage(Component.literal("§aВыровнен!"), true);
        } else {
            player.sendSystemMessage(Component.literal("§cОшибка: Вы не заморфлены!"));
        }
    }
}