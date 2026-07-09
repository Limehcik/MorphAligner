package com.limehcik.morphaligner.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record AlignPayload() implements CustomPacketPayload {
    public static final Type<AlignPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("morphaligner", "align"));

    public static final StreamCodec<FriendlyByteBuf, AlignPayload> STREAM_CODEC = StreamCodec.unit(new AlignPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}