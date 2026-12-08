

package com.xanecraft.horrorcontrol;

import net.neoforged.fml.common.Mod;

@Mod(HorrorControl.MOD_ID)
public class HorrorControl {

    public static final String MOD_ID = "horrorcontrol";

    public HorrorControl(net.neoforged.bus.api.IEventBus modEventBus) {
        HorrorAttachments.register(modEventBus);

        System.out.println("[Horror Control] Player protection system loaded!");
    }
}

