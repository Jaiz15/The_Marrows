package jaiz.marrows.entity;

import jaiz.marrows.Marrows;
import jaiz.marrows.entity.harrowed.HarrowedEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntities {

    public static final EntityType<HarrowedEntity> HARROWED = registerEntityType("harrowed",
            EntityType.Builder.create(HarrowedEntity::new, SpawnGroup.MONSTER)
                    .dimensions(0.5f, 2.95f));

    public static final EntityType<EnderPearlEntity> INFECTED_ENDER_PEARL = registerEntityType(
            "infected_ender_pearl",
            EntityType.Builder.<EnderPearlEntity>create(EnderPearlEntity::new, SpawnGroup.MISC)
                    .dropsNothing()
                    .dimensions(0.25F, 0.25F)
                    .maxTrackingRange(4)
                    .trackingTickInterval(10)
    );


    public static <T extends Entity> EntityType<T> registerEntityType(String path, EntityType.Builder<T> entityTypeBuilder) {
        Identifier id = Identifier.of(Marrows.MOD_ID, path);
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, id);
        return Registry.register(Registries.ENTITY_TYPE, key, entityTypeBuilder.build(key));
    }
}

