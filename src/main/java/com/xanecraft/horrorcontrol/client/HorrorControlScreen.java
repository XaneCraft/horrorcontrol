
package com.xanecraft.horrorcontrol.client;

import com.xanecraft.horrorcontrol.network.SetHorrorSettingPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

public class HorrorControlScreen extends Screen {

    private final Screen parent;

    private static boolean itWasMyMistakeEnabled = true;

    public HorrorControlScreen(Screen parent) {
        super(Component.literal("Horror Control"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();

        this.addRenderableWidget(
                CycleButton.onOffBuilder(itWasMyMistakeEnabled)
                        .create(
                                this.width / 2 - 100,
                                this.height / 2 - 10,
                                200,
                                20,
                                Component.literal("It Was My Mistake"),
                                (button, enabled) -> {
                                    itWasMyMistakeEnabled = enabled;

                                    if (Minecraft.getInstance().player != null) {
                                        ClientPacketDistributor.sendToServer(
                                                new SetHorrorSettingPayload(
                                                        "it_was_my_mistake",
                                                        enabled
                                                )
                                        );
                                    }
                                }
                        )
        );

        this.addRenderableWidget(
                Button.builder(
                        Component.literal("Back"),
                        button -> this.minecraft.setScreen(this.parent)
                )
                .bounds(
                        this.width / 2 - 100,
                        this.height / 2 + 30,
                        200,
                        20
                )
                .build()
        );
    }
}
