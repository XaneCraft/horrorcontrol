
package com.xanecraft.horrorcontrol.client;

import com.xanecraft.horrorcontrol.HorrorControl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(
        modid = HorrorControl.MOD_ID,
        value = Dist.CLIENT
)
public final class HorrorControlClientEvents {

    private HorrorControlClientEvents() {
    }

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        Screen screen = event.getScreen();

        if (!(screen instanceof TitleScreen)
                && !(screen instanceof PauseScreen)) {
            return;
        }

        int buttonX;
        int buttonY;

        if (screen instanceof TitleScreen) {
            buttonX = 8;
            buttonY = 8;
        } else {
            buttonX = 8;
            buttonY = screen.height - 28;
        }

        Button button = Button.builder(
                Component.literal("Horror Control"),
                clicked -> Minecraft.getInstance().setScreen(
                        new HorrorControlScreen(screen)
                )
        ).bounds(
                buttonX,
                buttonY,
                120,
                20
        ).build();

        event.addListener(button);
    }
}
