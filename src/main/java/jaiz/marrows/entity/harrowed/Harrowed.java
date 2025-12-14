package jaiz.marrows.entity.harrowed;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
public class Harrowed extends EntityModel<HarrowedRenderState> {
	private final ModelPart harrowed;
	private final ModelPart head;
	private final ModelPart head_top;
	private final Animation walkingAnimation;

	public Harrowed(ModelPart root) {
		super(root);
		this.harrowed = root.getChild("harrowed");
		this.head = root.getChild("harrowed").getChild("body").getChild("head");
		this.head_top = root.getChild("harrowed").getChild("body").getChild("head").getChild("head_top");
		this.walkingAnimation = HarrowedAnimation.WALK.createAnimation(harrowed);
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData harrowed = modelPartData.addChild("harrowed", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.0F));

		ModelPartData body = harrowed.addChild("body", ModelPartBuilder.create().uv(32, 16).cuboid(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -27.0F, 0.0F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -12.0F, 0.0F));

		ModelPartData headwear = head.addChild("headwear", ModelPartBuilder.create().uv(0, 16).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(-0.1F))
		.uv(40, 0).cuboid(-4.0F, -8.0F, 3.7F, 8.0F, 8.0F, 0.0F, new Dilation(-0.15F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

		ModelPartData head_top = head.addChild("head_top", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -4.0F, 0.0F));

		ModelPartData right_arm = body.addChild("right_arm", ModelPartBuilder.create().uv(56, 0).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 30.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(-5.0F, -10.0F, 0.0F));

		ModelPartData left_arm = body.addChild("left_arm", ModelPartBuilder.create().uv(56, 0).mirrored().cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 30.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.origin(5.0F, -10.0F, 0.0F));

		ModelPartData right_leg = harrowed.addChild("right_leg", ModelPartBuilder.create().uv(56, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, -30.0F, 0.0F));

		ModelPartData left_leg = harrowed.addChild("left_leg", ModelPartBuilder.create().uv(56, 0).mirrored().cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.origin(2.0F, -30.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 32);
	}

	public ModelPart getPart() {
		return harrowed;
	}

	public void setAngles(HarrowedRenderState state) {
		super.setAngles(state);
		this.getPart().traverse().forEach(ModelPart::resetTransform);
		this.head.pitch = state.pitch * (float) (Math.PI / 180.0);
		this.head.yaw = state.relativeHeadYaw * (float) (Math.PI / 180.0);
		this.walkingAnimation.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude, 1.5F, 2.5F);

		if (state.angry) {
			this.head_top.originY -= 7.0F;
		}
	}


}