package jaiz.marrows.entity.harrowed;


import jaiz.marrows.Marrows;
import jaiz.marrows.entity.ModModelLayers;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;

public class HarrowedRenderer extends MobEntityRenderer<HarrowedEntity, HarrowedRenderState, Harrowed> {

    private static final Identifier TEXTURE = Identifier.of(Marrows.MOD_ID, "textures/entity/harrowed.png");

    private final Random random = Random.create();

    public HarrowedRenderer(EntityRendererFactory.Context context) {
        super(context, new Harrowed(context.getPart(ModModelLayers.HARROWED)), 0.5f);
        this.addFeature(new HarrowEyesRenderer<>(this));
    }

    public HarrowedRenderState createRenderState() {
        return new HarrowedRenderState();
    }


    public Vec3d getPositionOffset(HarrowedRenderState state) {
        Vec3d vec3d = super.getPositionOffset(state);
        if (state.angry) {
            double d = 0.02 * state.baseScale;
            return vec3d.add(this.random.nextGaussian() * d, 0.0, this.random.nextGaussian() * d);
        } else {
            return vec3d;
        }
    }


    @Override
    public Identifier getTexture(HarrowedRenderState state) {
        return TEXTURE;
    }

    public void updateRenderState(HarrowedEntity entity, HarrowedRenderState state, float f) {
        super.updateRenderState(entity, state, f);
        state.angry = entity.isAngry();
    }
}
