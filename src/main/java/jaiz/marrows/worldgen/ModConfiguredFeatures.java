package jaiz.marrows.worldgen;
import jaiz.marrows.worldgen.feature_types.EyeFeature;
import net.minecraft.registry.*;
import net.minecraft.world.gen.feature.*;

public class ModConfiguredFeatures {

    //configured feature type
    public static final Feature<DefaultFeatureConfig> EYE_FEATURE = register("eye_feature", new EyeFeature(DefaultFeatureConfig.CODEC));

    private static <C extends FeatureConfig, F extends Feature<C>> F register(String name, F feature) {
        return Registry.register(Registries.FEATURE, name, feature);
    }

    public static void registerConfiguredFeatures() {
    }
}
