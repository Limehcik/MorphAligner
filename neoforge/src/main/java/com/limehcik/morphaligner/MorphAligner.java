package com.limehcik.morphaligner;


import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(Constants.MOD_ID)
public class MorphAligner {
    public MorphAligner(IEventBus modEventBus) {
        PlatformImpl.registerBridge(NeoForgeNetwork::sendToServer);
        NeoForge.EVENT_BUS.addListener(this::onClientTick);
    }

    private void onClientTick(ClientTickEvent.Post event) {
        ClientShiftHandler.onClientTick(net.minecraft.client.Minecraft.getInstance());
    }
}