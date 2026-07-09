package com.limehcik.morphaligner;

import com.limehcik.morphaligner.network.AlignPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class FabricNetwork {

    public static void register() {
        PayloadTypeRegistry.playC2S().register(AlignPayload.TYPE, AlignPayload.STREAM_CODEC);

        ServerPlayNetworking.registerGlobalReceiver(AlignPayload.TYPE, (payload, context) -> {
            context.server().execute(() -> {
                MorphAlignerServer.processAlignRequest(context.player());
            });
        });
    }

    public static void sendToServer() {
        if (ClientPlayNetworking.canSend(AlignPayload.TYPE)) {
            ClientPlayNetworking.send(new AlignPayload());
        }
    }
}