package jaiz.marrows.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup GROUP = Registry.register(Registries.ITEM_GROUP, Identifier.of(jaiz.marrows.Marrows.MOD_ID, "marrows"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.marrows"))
                    .icon(() -> new ItemStack(Items.END_PORTAL_FRAME.asItem())).entries((displayContext, entries) -> {
                        // things go here
                        entries.add(ModItems.INFECTED_ENDER_PEARL);
                        entries.add(ModItems.HARROWED_SPAWN_EGG);
                        entries.add(ModItems.MARROW_HIVE);
                        entries.add(ModItems.MARROW_MULCH);
                        entries.add(ModItems.MARROW_RESPIRATOR);
                        entries.add(ModItems.MARROW_VESSEL);
                        entries.add(ModItems.MARROW_SHELL);
                        entries.add(ModItems.MARROW_GROWTH);
                        entries.add(ModItems.MARROW_EYE);
                        entries.add(ModItems.MARROW_REED);
                        entries.add(ModItems.GROWTH_POLYP);

                    }).build());

    public static void registerItemGroups() {
    }
}
