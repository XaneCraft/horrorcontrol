
package com.xanecraft.horrorcontrol.network;

import com.xanecraft.horrorcontrol.HorrorControl;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record SetHorrorSettingPayload(
        String setting,
        boolean enabled
) implements CustomPacketPayload {

    public static final Type<SetHorrorSettingPayload> TYPE =
            new Type<>(
                    Identifier.fromNamespaceAndPath(
                            HorrorControl.MOD_ID,
                            "set_horror_setting"
                    )
            );

    public static final StreamCodec<
            RegistryFriendlyByteBuf,
            SetHorrorSettingPayload
            > STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            SetHorrorSettingPayload::setting,
            ByteBufCodecs.BOOL,
            SetHorrorSettingPayload::enabled,
            SetHorrorSettingPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
