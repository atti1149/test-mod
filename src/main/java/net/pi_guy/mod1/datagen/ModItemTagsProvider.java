package net.pi_guy.mod1.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.pi_guy.mod1.item.ModItems;
import net.pi_guy.mod1.tags.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.TRANSFORMABLE_ITEMS_FOR_MYSTIC_BLOCK)
                .add(ModItems.getRK(ModItems.FLUORITE))
                .add(ModItems.getRK(Items.COAL))
                .add(ModItems.getRK(Items.DIAMOND))
                .add(ModItems.getRK(ModItems.OCEANIUM_INGOT))
                .add(ModItems.getRK(Items.ANCIENT_DEBRIS));

        tag(ModTags.Items.FLUORITE_REPAIR)
                .add(ModItems.getRK(ModItems.FLUORITE));


        tag(ItemTags.SWORDS)
                .add(ModItems.getRK(ModItems.FLUORITE_SWORD));

        tag(ItemTags.PICKAXES)
                .add(ModItems.getRK(ModItems.FLUORITE_PICKAXE));

        tag(ItemTags.SHOVELS)
                .add(ModItems.getRK(ModItems.FLUORITE_SHOVEL));

        tag(ItemTags.AXES)
                .add(ModItems.getRK(ModItems.FLUORITE_AXE));

        tag(ItemTags.HOES)
                .add(ModItems.getRK(ModItems.FLUORITE_HOE));

        tag(ItemTags.SPEARS)
                .add(ModItems.getRK(ModItems.FLUORITE_SPEAR));

    }

}
