package jaiz.marrows.mixin;


import com.google.common.collect.Lists;
import jaiz.marrows.statuseffects.ModStatusEffects;
import jaiz.marrows.util.MarrowSicknessFog;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.fog.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.resource.SynchronousResourceReloader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import java.util.List;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin implements SynchronousResourceReloader, AutoCloseable {

    /**
     * @Jaiz
     * @So I can yeah
     */
    @Overwrite
    private boolean hasBlindnessOrDarkness(Camera camera) {
        return !(camera.getFocusedEntity() instanceof LivingEntity livingEntity)
                ? false
                : livingEntity.hasStatusEffect(StatusEffects.BLINDNESS)
                || livingEntity.hasStatusEffect(StatusEffects.DARKNESS)
                || livingEntity.hasStatusEffect(ModStatusEffects.MARROW_SICKNESS);
    }

}
