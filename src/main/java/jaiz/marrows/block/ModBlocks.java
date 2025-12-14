package jaiz.marrows.block;

import jaiz.marrows.Marrows;
import jaiz.marrows.block.custom.HiveBlock;
import jaiz.marrows.block.custom.MarrowEyeBlock;
import jaiz.marrows.sound.ModBlockSoundsGroups;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;

import java.util.function.Function;
import java.util.function.ToIntFunction;

public class ModBlocks {

    //Main Bits
    public static final Block MARROW_MULCH = registerBlock("marrow_mulch",
            Block::new, Block.Settings.copy(Blocks.DIRT).sounds(BlockSoundGroup.MUD).mapColor(MapColor.BROWN)
                    .strength(1.0F, 3.0F));
    public static final Block MARROW_VESSEL = registerBlock("marrow_vessel",
            PillarBlock::new, Block.Settings.copy(Blocks.BONE_BLOCK).mapColor(MapColor.BROWN)
                    .strength(1.5F, 6.0F));
    public static final Block MARROW_RESPIRATOR = registerBlock("marrow_respirator",
            Block::new, Block.Settings.copy(Blocks.END_STONE).sounds(BlockSoundGroup.MUD).mapColor(MapColor.BROWN)
                    .strength(1.0F, 6.0F));
    public static final Block MARROW_GROWTH = registerBlock("marrow_growth",
            Block::new, Block.Settings.copy(Blocks.END_STONE).sounds(BlockSoundGroup.NETHERRACK).mapColor(MapColor.DULL_RED)
                    .strength(2.0F, 6.0F));
    public static final Block MARROW_SHELL = registerBlock("marrow_shell",
            Block::new, Block.Settings.copy(Blocks.END_STONE).mapColor(MapColor.BROWN));

    public static final Block MARROW_HIVE = registerBlock("marrow_hive",
            HiveBlock::new, Block.Settings.copy(Blocks.END_STONE)
                    .mapColor(MapColor.DULL_RED)
                    .sounds(BlockSoundGroup.NETHERRACK)
                    .strength(2.0F, 6.0F));

    public static final Block MARROW_EYE = registerBlock("marrow_eye",
            MarrowEyeBlock::new, Block.Settings.copy(Blocks.DIRT)
                    .nonOpaque()
                    .strength(1.0F, 2.0F)
                    .ticksRandomly()
                    .mapColor(MapColor.PINK)
                    .noCollision()
                    .sounds(ModBlockSoundsGroups.MARROW_EYE)
                    .luminance(createLightLevelFromEyeBlockState(5)));


    public static final Block MARROW_REED = registerBlock(
            "marrow_reed",
            ShortPlantBlock::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.BROWN)
                    .replaceable()
                    .noCollision()
                    .breakInstantly()
                    .sounds(BlockSoundGroup.GRASS)
                    .offset(AbstractBlock.OffsetType.XYZ)
                    .burnable()
                    .pistonBehavior(PistonBehavior.DESTROY)
    );
    public static final Block GROWTH_POLYP = registerBlock(
            "growth_polyp",
            ShortPlantBlock::new,
            AbstractBlock.Settings.create()
                    .mapColor(MapColor.BROWN)
                    .noCollision()
                    .breakInstantly()
                    .sounds(BlockSoundGroup.GRASS)
                    .offset(AbstractBlock.OffsetType.XYZ)
                    .burnable()
                    .pistonBehavior(PistonBehavior.DESTROY)
    );

    public static ToIntFunction<BlockState> createLightLevelFromEyeBlockState(int litLevel) {
        return state -> state.get(BlockProperties.EYE_STATE) ? litLevel : 0;
    }

    public static <B extends Block> B registerBlock(String name, Function<AbstractBlock.Settings, B> factory, AbstractBlock.Settings settings) {
        RegistryKey<Block> key = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(Marrows.MOD_ID, name));
        B block = factory.apply(settings.registryKey(key));

        return Registry.register(Registries.BLOCK, key, block);
    }

    public static void registerModBlocks() {
        Marrows.LOGGER.info("Registering ModBlocks for " + Marrows.MOD_ID);
    }

}
