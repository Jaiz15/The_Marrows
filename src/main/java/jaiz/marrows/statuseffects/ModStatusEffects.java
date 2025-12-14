package jaiz.marrows.statuseffects;

import jaiz.marrows.Marrows;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModStatusEffects {

    public static RegistryEntry.Reference<StatusEffect> MARROW_SICKNESS;


    public static RegistryEntry.Reference<StatusEffect> registerMarrowStatusEffect(String name) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(Marrows.MOD_ID, name),
                new MarrowStatusEffect(StatusEffectCategory.HARMFUL, 5882118, ParticleTypes.ASH).addAttributeModifier(
                        EntityAttributes.MOVEMENT_SPEED, Identifier.of(Marrows.MOD_ID, "effects/marrow_sickness"), -0.25F, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                ));

    }

    public static void registerModEffects() {
        MARROW_SICKNESS = registerMarrowStatusEffect("marrow_sickness");
        Marrows.LOGGER.info("Registering Mod Effects for " + Marrows.MOD_ID);
    }
}
