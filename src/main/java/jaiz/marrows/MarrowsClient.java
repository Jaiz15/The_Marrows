package jaiz.marrows;

import jaiz.marrows.block.ModBlocks;
import jaiz.marrows.entity.harrowed.Harrowed;
import jaiz.marrows.entity.harrowed.HarrowedRenderer;
import jaiz.marrows.entity.ModEntities;
import jaiz.marrows.entity.ModModelLayers;
import jaiz.marrows.util.TheEyesParticle;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class MarrowsClient implements ClientModInitializer {


	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap. putBlock(ModBlocks.MARROW_EYE, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap. putBlock(ModBlocks.GROWTH_POLYP, BlockRenderLayer.CUTOUT);
		BlockRenderLayerMap. putBlock(ModBlocks.MARROW_REED, BlockRenderLayer.CUTOUT);

		EntityRendererRegistry.register(ModEntities.HARROWED, HarrowedRenderer::new);
		EntityModelLayerRegistry.registerModelLayer(ModModelLayers.HARROWED, Harrowed::getTexturedModelData);

		EntityRendererRegistry.register(ModEntities.INFECTED_ENDER_PEARL, FlyingItemEntityRenderer::new);

		ParticleFactoryRegistry.getInstance().register(Marrows.THE_EYES, TheEyesParticle.eyeFactory::new);

	}
}