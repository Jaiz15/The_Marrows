package jaiz.marrows.entity.harrowed;


import jaiz.marrows.Marrows;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.util.Identifier;


@Environment(EnvType.CLIENT)
public class HarrowEyesRenderer<M extends Harrowed> extends EyesFeatureRenderer<HarrowedRenderState, M> {

    private static final RenderLayer GLOW = RenderLayer.getEyes(Identifier.of(Marrows.MOD_ID, "textures/entity/harrowed_glow.png"));

    public HarrowEyesRenderer(FeatureRendererContext<HarrowedRenderState, M> featureRendererContext) {
        super(featureRendererContext);
    }


    @Override
    public RenderLayer getEyesTexture() {
        return GLOW;
    }
}


