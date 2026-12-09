
package com.xanecraft.horrorcontrol.client;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class HorrorControlScreen extends Screen {

    private final Screen parent;

    public HorrorControlScreen(Screen parent) {
        super(Component.literal("Horror Control"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();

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
