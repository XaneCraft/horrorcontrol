
package com.xanecraft.horrorcontrol.network;

import com.xanecraft.horrorcontrol.HorrorSettings;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class HorrorControlNetwork {

    private HorrorControlNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(
                SetHorrorSettingPayload.TYPE,
                SetHorrorSettingPayload.STREAM_CODEC,
                HorrorControlNetwork::handleSetting
        );
    }

    private static void handleSetting(
            SetHorrorSettingPayload payload,
            IPayloadContext context
    ) {
        context.enqueueWork(() -> {
            Player player = context.player();

            switch (payload.setting()) {
                case "it_was_my_mistake" ->
                        HorrorSettings.setItWasMyMistake(
                                player, payload.enabled()
                        );

                case "from_the_fog" ->
                        HorrorSettings.setFromTheFog(
                                player, payload.enabled()
                        );

                case "presence_of_herobrine" ->
                        HorrorSettings.setPresenceOfHerobrine(
                                player, payload.enabled()
                        );

                case "hollow_steve" ->
                        HorrorSettings.setHollowSteve(
                                player, payload.enabled()
                        );

                default -> {
                    // Ignore unknown settings.
                }
            }
        });
    }
}
