package jaiz.marrows.datagen;

import jaiz.marrows.block.ModBlocks;
import jaiz.marrows.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.createLogTexturePool(ModBlocks.MARROW_VESSEL).log(ModBlocks.MARROW_VESSEL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MARROW_GROWTH);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MARROW_SHELL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MARROW_HIVE);

        blockStateModelGenerator.registerTintableCross(ModBlocks.MARROW_REED, BlockStateModelGenerator.CrossType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.GROWTH_POLYP, BlockStateModelGenerator.CrossType.NOT_TINTED);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.INFECTED_ENDER_PEARL, Models.GENERATED);
        itemModelGenerator.register(ModItems.HARROWED_SPAWN_EGG, Models.GENERATED);
    }
}
