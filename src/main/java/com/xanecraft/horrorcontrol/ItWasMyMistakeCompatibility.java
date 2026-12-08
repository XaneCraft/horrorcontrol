
package com.xanecraft.horrorcontrol;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(
        modid = HorrorControl.MOD_ID,
        bus = EventBusSubscriber.Bus.GAME
)
public final class ItWasMyMistakeCompatibility {

    private ItWasMyMistakeCompatibility() {
    }

    private static boolean isStop(Entity entity) {
        if (entity == null) {
            return false;
        }

        String entityId =
                BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).toString();

        return entityId.equals("itwasmymistake:stop")
                || entityId.equals("itwasmymistake:stop_hidden");
    }

    @SubscribeEvent
    public static void onTargetChange(LivingChangeTargetEvent event) {
        if (!isStop(event.getEntity())) {
            return;
        }

        if (event.getNewAboutToBeSetTarget() instanceof Player player
                && HorrorProtection.shouldProtectFromItWasMyMistake(player)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        if (!HorrorProtection.shouldProtectFromItWasMyMistake(player)) {
            return;
        }

        Entity attacker = event.getSource().getEntity();
        Entity directAttacker = event.getSource().getDirectEntity();

        if (isStop(attacker) || isStop(directAttacker)) {
            event.setCanceled(true);
        }
    }
}
