package com.limehcik.morphaligner;

import net.fabricmc.api.ModInitializer;

public class MorphAligner implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FabricNetwork.register();
        PlatformImpl.registerBridge(FabricNetwork::sendToServer);
    }
}
