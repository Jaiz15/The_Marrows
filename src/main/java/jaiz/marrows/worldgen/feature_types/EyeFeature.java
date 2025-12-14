package jaiz.marrows.worldgen.feature_types;

import com.mojang.serialization.Codec;
import jaiz.marrows.block.ModBlocks;
import jaiz.marrows.block.custom.MarrowEyeBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.VineBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class EyeFeature extends Feature<DefaultFeatureConfig> {
    public EyeFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        BlockPos blockPos = context.getOrigin();
        context.getConfig();
        if (!context.getWorld().isAir(blockPos)) {
            return false;
        } else {
            for (Direction direction : Direction.values()) {
                if (MarrowEyeBlock.shouldConnectTo(context.getWorld(), blockPos.offset(direction), direction)) {
                    context.getWorld().setBlockState(blockPos, ModBlocks.MARROW_EYE.getDefaultState().with(MarrowEyeBlock.FACING, direction.getOpposite()), Block.NOTIFY_LISTENERS);
                    return true;
                }
            }
            return false;
        }
    }
}
