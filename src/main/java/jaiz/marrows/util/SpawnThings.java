package jaiz.marrows.util;

import jaiz.marrows.entity.ModEntities;
import jaiz.marrows.entity.harrowed.HarrowedEntity;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.world.Heightmap;

public class SpawnThings {
    public static void addPlacedSpawn() {
        SpawnRestriction.register(ModEntities.HARROWED, SpawnRestriction.getLocation(ModEntities.HARROWED),
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HarrowedEntity::canSpawn);
    }
}
