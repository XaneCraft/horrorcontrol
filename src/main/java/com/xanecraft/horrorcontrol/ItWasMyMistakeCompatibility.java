
package com.xanecraft.horrorcontrol;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = HorrorControl.MOD_ID)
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
    public static void onStopTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Mob mob)) {
            return;
        }

        if (!isStop(mob)) {
            return;
        }

        if (mob.getTarget() instanceof Player player
                && HorrorProtection.shouldProtectFromItWasMyMistake(player)) {
            mob.setTarget(null);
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
