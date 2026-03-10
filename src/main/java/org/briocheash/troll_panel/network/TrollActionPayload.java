package org.briocheash.troll_panel.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record TrollActionPayload(TrollAction action) implements CustomPacketPayload {
    public static final Type<TrollActionPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("troll_panel", "action"));
    public static final StreamCodec<FriendlyByteBuf, TrollActionPayload> STREAM_CODEC =
            StreamCodec.of(
                    (buf, payload) -> buf.writeEnum(payload.action()),
                    buf -> new TrollActionPayload(buf.readEnum(TrollAction.class))
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
