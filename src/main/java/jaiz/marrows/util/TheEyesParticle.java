package jaiz.marrows.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class TheEyesParticle extends BillboardParticle {

    TheEyesParticle(
            ClientWorld world, double x, double y, double z, Sprite sprite, float gravity, float f, boolean bl, boolean bl2, float size, float initialYVelocity
    ) {
        super(world, x, y, z, sprite);
        this.maxAge = 300;
        this.gravityStrength = gravity * 1.2F * 0.0025F;
        float g = size * (this.random.nextBoolean() ? 0.05F : 0.075F);
        this.scale = g;
        this.setBoundingBoxSpacing(g, g);
        this.velocityMultiplier = 1.0F;
        this.velocityY = -initialYVelocity;
        float h = this.random.nextFloat();
    }

    @Override
    public BillboardParticle.RenderType getRenderType() {
        return BillboardParticle.RenderType.PARTICLE_ATLAS_TRANSLUCENT;
    }

    @Override
    public int getBrightness(float tint) {
        int i = super.getBrightness(tint);
        int k = i >> 16 & 0xFF;
        return 240 | k << 16;
    }

    @Environment(EnvType.CLIENT)
    public static class eyeFactory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider spriteProvider;

        public eyeFactory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        public Particle createParticle(
                SimpleParticleType simpleParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random
        ) {
            TheEyesParticle particle = new TheEyesParticle(clientWorld, d, e, f, this.spriteProvider.getSprite(random), 0.0F, 0.0F, false, false, random.nextFloat() + 0.5f, 0.0F);
            particle.setMaxAge(random.nextInt(200) + 20);
            particle.scale(random.nextInt(3) + 2);
            return particle;
        }
    }

}
