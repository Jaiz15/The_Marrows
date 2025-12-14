package jaiz.marrows.sound;

import jaiz.marrows.Marrows;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    public static final SoundEvent EYE_CLOSE = registerSoundEvent("eye_close");
    public static final SoundEvent EYE_PLACE = registerSoundEvent("eye_place");
    public static final SoundEvent EYE_BREAK = registerSoundEvent("eye_break");
    public static final SoundEvent EYE_SPLAT = registerSoundEvent("eye_splat");

    public static final SoundEvent HIVE_HEART = registerSoundEvent("hive_heart");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.of(Marrows.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));

    }

    public static void registerSounds() {
    }
}
