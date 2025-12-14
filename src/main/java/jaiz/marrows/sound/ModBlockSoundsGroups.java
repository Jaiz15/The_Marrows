package jaiz.marrows.sound;

import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;

public class ModBlockSoundsGroups {

    public static final BlockSoundGroup MARROW_EYE = new BlockSoundGroup(
            1.0F,
            0.9F,
            ModSounds.EYE_BREAK,
            ModSounds.EYE_SPLAT,
            ModSounds.EYE_PLACE,
            ModSounds.EYE_SPLAT,
            ModSounds.EYE_SPLAT
    );

    public static final BlockSoundGroup RESPIRATOR = new BlockSoundGroup(
            1.0F,
            1.0F,
            SoundEvents.BLOCK_RESIN_BRICKS_BREAK,
            SoundEvents.BLOCK_RESIN_BRICKS_STEP,
            SoundEvents.BLOCK_RESIN_BRICKS_PLACE,
            SoundEvents.BLOCK_RESIN_BRICKS_HIT,
            SoundEvents.BLOCK_RESIN_BRICKS_FALL
    );

    public static final BlockSoundGroup MARROWS_BLOCK = new BlockSoundGroup(
            1.0F,
            1.0F,
            SoundEvents.BLOCK_RESIN_BRICKS_BREAK,
            SoundEvents.BLOCK_RESIN_BRICKS_STEP,
            SoundEvents.BLOCK_RESIN_BRICKS_PLACE,
            SoundEvents.BLOCK_RESIN_BRICKS_HIT,
            SoundEvents.BLOCK_RESIN_BRICKS_FALL
    );

    public static final BlockSoundGroup PLACEHOLDER = new BlockSoundGroup(
            1.0F,
            1.0F,
            SoundEvents.BLOCK_RESIN_BRICKS_BREAK,
            SoundEvents.BLOCK_RESIN_BRICKS_STEP,
            SoundEvents.BLOCK_RESIN_BRICKS_PLACE,
            SoundEvents.BLOCK_RESIN_BRICKS_HIT,
            SoundEvents.BLOCK_RESIN_BRICKS_FALL
    );

    public static void registerBlockSounds() {
    }
}
