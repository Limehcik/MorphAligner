package com.limehcik.morphaligner;

import com.limehcik.morphaligner.network.AlignPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = "morphaligner", bus = EventBusSubscriber.Bus.MOD)
public class NeoForgeNetwork {

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
                AlignPayload.TYPE,
                AlignPayload.STREAM_CODEC,
                (payload, context) -> {
                    context.enqueueWork(() -> {
                        MorphAlignerServer.processAlignRequest((ServerPlayer) context.player());
                    });
                }
        );
    }

    public static void sendToServer() {
        PacketDistributor.sendToServer(new AlignPayload());
    }
}