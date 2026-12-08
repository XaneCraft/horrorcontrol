
package com.xanecraft.horrorcontrol;

import net.minecraft.world.entity.player.Player;

public final class HorrorProtection {

    private HorrorProtection() {
    }

    public static HorrorPreferences getPreferences(Player player) {
        return player.getData(HorrorAttachments.HORROR_PREFERENCES);
    }

    public static boolean isItWasMyMistakeEnabled(Player player) {
        return getPreferences(player).itWasMyMistake();
    }

    public static boolean isFromTheFogEnabled(Player player) {
        return getPreferences(player).fromTheFog();
    }

    public static boolean isPresenceOfHerobrineEnabled(Player player) {
        return getPreferences(player).presenceOfHerobrine();
    }

    public static boolean shouldProtectFromItWasMyMistake(Player player) {
        return !isItWasMyMistakeEnabled(player);
    }

    public static boolean shouldProtectFromFromTheFog(Player player) {
        return !isFromTheFogEnabled(player);
    }

    public static boolean shouldProtectFromPresenceOfHerobrine(Player player) {
        return !isPresenceOfHerobrineEnabled(player);
    }
}
