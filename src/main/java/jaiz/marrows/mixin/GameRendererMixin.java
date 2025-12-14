package jaiz.marrows.mixin;


import com.google.common.collect.Lists;
import jaiz.marrows.statuseffects.ModStatusEffects;
import jaiz.marrows.util.MarrowSicknessFog;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.*;
import net.minecraft.client.util.Pool;
import net.minecraft.util.Identifier;
import net.minecraft.world.waypoint.TrackedWaypoint;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin implements TrackedWaypoint.PitchProvider, AutoCloseable {
    @Unique
    private static final Identifier SICKNESS_ID = Identifier.of("marrows","sickness");
    @Unique
    private static final Identifier BLUR_ID = Identifier.ofVanilla("blur");

    @Nullable
    @Shadow
    private Identifier postProcessorId;
    @Shadow
    private boolean postProcessorEnabled;


    @Mutable
    @Final
    @Shadow
    private final MinecraftClient client;

    @Shadow
    private final Pool pool = new Pool(3);

    protected GameRendererMixin(MinecraftClient client) {
        this.client = client;
    }

    @Inject(at = @At("TAIL"), method = "renderWorld")
    private void init(CallbackInfo ci) {
        assert client != null;
        ClientPlayerEntity clientPlayerEntity = this.client.player;
        assert clientPlayerEntity != null;
        if(clientPlayerEntity.hasStatusEffect(ModStatusEffects.MARROW_SICKNESS)){
        this.setPostProcessor(Identifier.ofVanilla("marrow"));
        } else {
            this.clearPostProcessor();
        }
    }


    @Shadow
    private void setPostProcessor(Identifier id) {
        this.postProcessorId = id;
        this.postProcessorEnabled = true;
    }

    @Shadow public abstract void clearPostProcessor();


    @Unique
    public void renderSicknessDesaturation() {
        PostEffectProcessor postEffectProcessor = this.client.getShaderLoader().loadPostEffect(BLUR_ID, DefaultFramebufferSet.MAIN_ONLY);
        if (postEffectProcessor != null) {
            postEffectProcessor.render(this.client.getFramebuffer(), this.pool);
        }
    }

}
