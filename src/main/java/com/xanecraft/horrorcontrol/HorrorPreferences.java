
package com.xanecraft.horrorcontrol;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record HorrorPreferences(
        boolean itWasMyMistake,
        boolean fromTheFog,
        boolean presenceOfHerobrine,
        boolean hollowSteve
) {

    public static final Codec<HorrorPreferences> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.BOOL.optionalFieldOf("it_was_my_mistake", true)
                            .forGetter(HorrorPreferences::itWasMyMistake),

                    Codec.BOOL.optionalFieldOf("from_the_fog", true)
                            .forGetter(HorrorPreferences::fromTheFog),

                    Codec.BOOL.optionalFieldOf("presence_of_herobrine", true)
                            .forGetter(HorrorPreferences::presenceOfHerobrine),

                    Codec.BOOL.optionalFieldOf("hollow_steve", true)
                            .forGetter(HorrorPreferences::hollowSteve)
            ).apply(instance, HorrorPreferences::new));

    public static HorrorPreferences defaults() {
        return new HorrorPreferences(true, true, true, true);
    }
}

