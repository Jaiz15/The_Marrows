package jaiz.marrows.block;

import jaiz.marrows.Marrows;
import jaiz.marrows.block.blockentity.HiveBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BlockEntities {

    public static final BlockEntityType<HiveBlockEntity> HIVE_BLOCK_ENTITY = FabricBlockEntityTypeBuilder.create(HiveBlockEntity::new, ModBlocks.MARROW_HIVE).build();

    public static void registerBlockEntities() {
        Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Marrows.MOD_ID, "hive_block_entity"), HIVE_BLOCK_ENTITY);
    }

}
