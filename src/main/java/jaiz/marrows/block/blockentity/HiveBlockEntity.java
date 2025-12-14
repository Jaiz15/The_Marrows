package jaiz.marrows.block.blockentity;

import jaiz.marrows.Marrows;
import jaiz.marrows.block.BlockEntities;
import jaiz.marrows.sound.ModSounds;
import jaiz.marrows.statuseffects.ModStatusEffects;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

import java.util.List;
import java.util.Objects;

public class HiveBlockEntity extends BlockEntity implements TickableBlockEntity {

    public HiveBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.HIVE_BLOCK_ENTITY, pos, state);
    }

    int beatCount = 20;

    @Override
    public void tick() {
        beatCount--;
        if(this.world == null || this.world.isClient()) {return;}
                Box box = (new Box(pos).expand(16).stretch(0.0, world.getHeight(), 0.0));
        List<LivingEntity> list = world.getNonSpectatingEntities(LivingEntity.class, box);
        for (LivingEntity livingEntity  : list) {
            livingEntity.addStatusEffect(new StatusEffectInstance(ModStatusEffects.MARROW_SICKNESS,
                    30, 0, false, false));
        }

        if(beatCount < 0){
            world.playSound(null, pos, ModSounds.HIVE_HEART, SoundCategory.BLOCKS, 1.0F, 0.75f);
            beatCount = 20;
        }
    }
}
