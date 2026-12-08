
package com.xanecraft.horrorcontrol;

import net.minecraft.world.entity.player.Player;

public final class HorrorSettings {

    private HorrorSettings() {
    }

    public static void setItWasMyMistake(Player player, boolean enabled) {
        HorrorPreferences old = HorrorProtection.getPreferences(player);

        player.setData(
                HorrorAttachments.HORROR_PREFERENCES,
                new HorrorPreferences(
                        enabled,
                        old.fromTheFog(),
                        old.presenceOfHerobrine()
                )
        );
    }

    public static void setFromTheFog(Player player, boolean enabled) {
        HorrorPreferences old = HorrorProtection.getPreferences(player);

        player.setData(
                HorrorAttachments.HORROR_PREFERENCES,
                new HorrorPreferences(
                        old.itWasMyMistake(),
                        enabled,
                        old.presenceOfHerobrine()
                )
        );
    }

    public static void setPresenceOfHerobrine(Player player, boolean enabled) {
        HorrorPreferences old = HorrorProtection.getPreferences(player);

        player.setData(
                HorrorAttachments.HORROR_PREFERENCES,
                new HorrorPreferences(
                        old.itWasMyMistake(),
                        old.fromTheFog(),
                        enabled
                )
        );
    }
}
