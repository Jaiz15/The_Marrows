package jaiz.marrows.entity;

import jaiz.marrows.Marrows;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModModelLayers {

    public static final EntityModelLayer HARROWED =
            new EntityModelLayer(Identifier.of(Marrows.MOD_ID, "harrowed"), "main");

}
