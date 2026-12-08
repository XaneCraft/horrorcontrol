
package com.xanecraft.horrorcontrol;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class HorrorAttachments {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(
                    NeoForgeRegistries.Keys.ATTACHMENT_TYPES,
                    HorrorControl.MOD_ID
            );

    public static final Supplier<AttachmentType<HorrorPreferences>> HORROR_PREFERENCES =
            ATTACHMENT_TYPES.register(
                    "horror_preferences",
                    () -> AttachmentType.builder(HorrorPreferences::defaults)
                            .serialize(HorrorPreferences.CODEC.fieldOf("preferences"))
                            .copyOnDeath()
                            .build()
            );

    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }

    private HorrorAttachments() {
    }
}
