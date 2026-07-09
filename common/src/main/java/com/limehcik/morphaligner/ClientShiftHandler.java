package com.limehcik.morphaligner;

import net.blockomorph.utils.PlayerAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.world.BossEvent;
import java.util.UUID;

public class ClientShiftHandler {
    private static int shiftTicks = 0;
    private static boolean hasAligned = false;

    private static final UUID BOSS_BAR_ID = UUID.fromString("deadbeef-fade-babe-cafe-000000000001");
    private static final int MAX_TICKS = 20;
    private static boolean bossBarActive = false;

    public static void onClientTick(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (mc.level == null || player == null) return;

        if (!player.isShiftKeyDown()) {
            resetTimer(mc);
            return;
        }

        if (hasAligned) return;

        if (player instanceof PlayerAccessor pl && pl.isFullActive()) {
            shiftTicks++;

            int ticksLeft = MAX_TICKS - shiftTicks;

            if (ticksLeft > 0) {
                float progress = (float) ticksLeft / MAX_TICKS;

                BossEvent dummyEvent = new BossEvent(BOSS_BAR_ID, Component.literal("§eВыравнивание блока..."), BossEvent.BossBarColor.YELLOW, BossEvent.BossBarOverlay.PROGRESS) {};
                dummyEvent.setProgress(progress);

                if (!bossBarActive) {
                    mc.gui.getBossOverlay().update(ClientboundBossEventPacket.createAddPacket(dummyEvent));
                    bossBarActive = true;
                } else {
                    mc.gui.getBossOverlay().update(ClientboundBossEventPacket.createUpdateProgressPacket(dummyEvent));
                }

            } else {
                hasAligned = true;
                resetTimer(mc);

                if (NetworkBridge.INSTANCE != null) {
                    NetworkBridge.INSTANCE.sendAlignRequest();
                }
            }
        } else {
            resetTimer(mc);
        }
    }

    private static void resetTimer(Minecraft mc) {
        shiftTicks = 0;
        hasAligned = false;

        if (bossBarActive) {
            mc.gui.getBossOverlay().update(ClientboundBossEventPacket.createRemovePacket(BOSS_BAR_ID));
            bossBarActive = false;
        }
    }
}