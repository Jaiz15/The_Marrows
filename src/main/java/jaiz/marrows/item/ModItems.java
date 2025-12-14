package jaiz.marrows.item;

import jaiz.marrows.Marrows;
import jaiz.marrows.block.ModBlocks;
import jaiz.marrows.entity.ModEntities;
import jaiz.marrows.item.custom.InfectedEnderPearlItem;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

    public static final Item HARROWED_SPAWN_EGG = registerItem("harrowed_spawn_egg",
            SpawnEggItem::new, new Item.Settings().spawnEgg(ModEntities.HARROWED));

    public static final Item INFECTED_ENDER_PEARL = registerItem("infected_ender_pearl", InfectedEnderPearlItem::new, new Item.Settings().maxCount(16).useCooldown(1.0F));

    public static final Item MARROW_MULCH = registerBlockItem("marrow_mulch", ModBlocks.MARROW_MULCH);
    public static final Item MARROW_VESSEL = registerBlockItem("marrow_vessel", ModBlocks.MARROW_VESSEL);
    public static final Item MARROW_SHELL = registerBlockItem("marrow_shell", ModBlocks.MARROW_SHELL);
    public static final Item MARROW_EYE = registerBlockItem("marrow_eye", ModBlocks.MARROW_EYE);
    public static final Item MARROW_GROWTH = registerBlockItem("marrow_growth", ModBlocks.MARROW_GROWTH);
    public static final Item MARROW_RESPIRATOR = registerBlockItem("marrow_respirator", ModBlocks.MARROW_RESPIRATOR);

    public static final Item MARROW_REED = registerBlockItem("marrow_reed", ModBlocks.MARROW_REED);
    public static final Item GROWTH_POLYP = registerBlockItem("growth_polyp", ModBlocks.GROWTH_POLYP);

    public static final Item MARROW_HIVE = registerBlockItem("marrow_hive", ModBlocks.MARROW_HIVE);


    public static BlockItem registerBlockItem(String name, Block block) {
        return registerItem(name, settings -> new BlockItem(block, settings), new Item.Settings().useBlockPrefixedTranslationKey());
    }

    private static Function<Item.Settings, Item> createBlockItemWithUniqueName(Block block) {
        return settings -> new BlockItem(block, settings.useItemPrefixedTranslationKey());
    }

    public static <I extends Item> I registerItem(String name, Function<Item.Settings, I> factory, Item.Settings settings) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Marrows.MOD_ID, name));
        I item = factory.apply(settings.registryKey(key));

        if (item instanceof BlockItem blockItem) {
            blockItem.appendBlocks(Item.BLOCK_ITEMS, blockItem);
        }

        return Registry.register(Registries.ITEM, key, item);
    }

    public static Item registerItem(String id, Function<Item.Settings, Item> factory) {
        return registerItem(id, factory, new Item.Settings());
    }

    public static void registerModItems() {
        Marrows.LOGGER.info("registering Mod Items for " +  Marrows.MOD_ID);
    }
}

