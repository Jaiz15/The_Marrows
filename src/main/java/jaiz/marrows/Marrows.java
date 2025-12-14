package jaiz.marrows;

import jaiz.marrows.block.BlockEntities;
import jaiz.marrows.block.ModBlocks;
import jaiz.marrows.entity.harrowed.HarrowedEntity;
import jaiz.marrows.entity.ModEntities;
import jaiz.marrows.item.ModItemGroups;
import jaiz.marrows.item.ModItems;
import jaiz.marrows.sound.ModBlockSoundsGroups;
import jaiz.marrows.sound.ModSounds;
import jaiz.marrows.statuseffects.ModStatusEffects;
import jaiz.marrows.util.SpawnThings;
import jaiz.marrows.worldgen.ModConfiguredFeatures;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Marrows implements ModInitializer {
	public static final String MOD_ID = "marrows";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final SimpleParticleType THE_EYES = FabricParticleTypes.simple();

	@Override
	public void onInitialize() {
		ModBlocks.registerModBlocks();
		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();
		ModSounds.registerSounds();
		ModBlockSoundsGroups.registerBlockSounds();
		ModConfiguredFeatures.registerConfiguredFeatures();
		ModStatusEffects.registerModEffects();
		BlockEntities.registerBlockEntities();
		SpawnThings.addPlacedSpawn();

		//particles
		Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Marrows.MOD_ID, "the_eyes"), THE_EYES);

		FabricDefaultAttributeRegistry.register(ModEntities.HARROWED, HarrowedEntity.createAttributes());

		LOGGER.info("wsg gang how we doin");
	}
}