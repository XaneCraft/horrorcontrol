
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
                        old.presenceOfHerobrine(),
                        old.hollowSteve()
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
                        old.presenceOfHerobrine(),
                        old.hollowSteve()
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
                        enabled,
                        old.hollowSteve()
                )
        );
    }

    public static void setHollowSteve(Player player, boolean enabled) {
        HorrorPreferences old = HorrorProtection.getPreferences(player);

        player.setData(
                HorrorAttachments.HORROR_PREFERENCES,
                new HorrorPreferences(
                        old.itWasMyMistake(),
                        old.fromTheFog(),
                        old.presenceOfHerobrine(),
                        enabled
                )
        );
    }
}
