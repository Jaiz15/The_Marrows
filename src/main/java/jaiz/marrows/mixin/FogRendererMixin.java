package jaiz.marrows.mixin;


import com.google.common.collect.Lists;
import jaiz.marrows.util.MarrowSicknessFog;
import net.minecraft.client.render.fog.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;


import java.util.List;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin implements AutoCloseable {

    @Shadow
    private static final List<FogModifier> FOG_MODIFIERS = Lists.<FogModifier>newArrayList(
            new LavaFogModifier(),
            new PowderSnowFogModifier(),
            new MarrowSicknessFog(),
            new BlindnessEffectFogModifier(),
            new DarknessEffectFogModifier(),
            new WaterFogModifier(),
            new DimensionOrBossFogModifier(),
            new AtmosphericFogModifier()
    );
}
