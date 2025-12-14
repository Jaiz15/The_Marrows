package jaiz.marrows.block.custom;

import jaiz.marrows.block.BlockProperties;
import jaiz.marrows.sound.ModSounds;
import net.minecraft.block.*;
import net.minecraft.entity.*;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class MarrowEyeBlock extends Block  implements Waterloggable {
    public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
    public static final EnumProperty<Direction> FACING = Properties.FACING;
    public static final BooleanProperty EYE_STATE = BlockProperties.EYE_STATE;
    private final Map<Direction, VoxelShape> shapesByDirection;
    private final Map<Direction, VoxelShape> shapesByDirectionClosed;

    public MarrowEyeBlock(AbstractBlock.Settings settings) {
        super(settings);
        float height = 3;
        float heightClosed = 2;
        float width = 8;
        this.shapesByDirection = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(width, 16.0F - height, 16.0));
        this.shapesByDirectionClosed = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(width, 16.0F - heightClosed, 16.0));
        this.setDefaultState(this.getDefaultState().with(WATERLOGGED, false).with(FACING, Direction.UP).with(EYE_STATE, true));
    }


    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        if(state.get(EYE_STATE)) {
            return this.shapesByDirection.get(state.get(FACING));
        } else {
            return this.shapesByDirectionClosed.get(state.get(FACING));
        }
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        Direction direction = state.get(FACING);
        BlockPos blockPos = pos.offset(direction.getOpposite());
        return world.getBlockState(blockPos).isSideSolidFullSquare(world, blockPos, direction);
    }

    public static boolean shouldConnectTo(BlockView world, BlockPos pos, Direction direction) {
        return world.getBlockState(pos).isSideSolidFullSquare(world, pos, direction);
    }




    @Override
    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) {
        if (state.get(EYE_STATE)) {
            world.setBlockState(pos, state.with(EYE_STATE, false));
            world.playSound(null, pos, ModSounds.EYE_CLOSE, SoundCategory.BLOCKS, 1f, 1f);
        }
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (!state.get(EYE_STATE)) {
            world.setBlockState(pos, state.with(EYE_STATE, true));
            world.playSound(null, pos, ModSounds.EYE_CLOSE, SoundCategory.BLOCKS, 1f, 1f);
        } else {
            world.setBlockState(pos, state.with(EYE_STATE, false));
            world.playSound(null, pos, ModSounds.EYE_CLOSE, SoundCategory.BLOCKS, 1f, 1f);
        }
    }

    @Override
    protected BlockState getStateForNeighborUpdate(
            BlockState state,
            WorldView world,
            ScheduledTickView tickView,
            BlockPos pos,
            Direction direction,
            BlockPos neighborPos,
            BlockState neighborState,
            Random random
    ) {
        if (state.get(WATERLOGGED)) {
            tickView.scheduleFluidTick(pos, Fluids.WATER, Fluids.WATER.getTickRate(world));
        }

        return direction == state.get(FACING).getOpposite() && !state.canPlaceAt(world, pos)
                ? Blocks.AIR.getDefaultState()
                : super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }

    @Nullable
    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        WorldAccess worldAccess = ctx.getWorld();
        BlockPos blockPos = ctx.getBlockPos();
        return this.getDefaultState().with(WATERLOGGED, worldAccess.getFluidState(blockPos).getFluid() == Fluids.WATER)
                .with(FACING, ctx.getSide()).with(EYE_STATE, true);
    }

    @Override
    protected BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.get(WATERLOGGED) ? Fluids.WATER.getStill(false) : super.getFluidState(state);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED, FACING, EYE_STATE);
    }
}
