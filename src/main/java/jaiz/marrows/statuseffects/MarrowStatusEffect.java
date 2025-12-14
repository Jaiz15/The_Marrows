package jaiz.marrows.statuseffects;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.server.world.ServerWorld;

public class MarrowStatusEffect extends StatusEffect {
    protected MarrowStatusEffect(StatusEffectCategory statusEffectCategory, int i, ParticleEffect particleEffect) {
        super(statusEffectCategory, i, particleEffect);

    }

}
