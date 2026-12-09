
package com.xanecraft.horrorcontrol.network;

import com.xanecraft.horrorcontrol.HorrorControl;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record HorrorSettingStatePayload(boolean enabled)
        implements CustomPacketPayload {

    public static final Type<HorrorSettingStatePayload> TYPE =
            new Type<>(
                    Identifier.fromNamespaceAndPath(
                            HorrorControl.MOD_ID,
                            "horror_setting_state"
                    )
            );

    public static final StreamCodec<
            RegistryFriendlyByteBuf,
            HorrorSettingStatePayload
            > STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            HorrorSettingStatePayload::enabled,
            HorrorSettingStatePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
