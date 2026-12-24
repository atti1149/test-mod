package net.pi_guy.mod1.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.pi_guy.mod1.block.ModBlocks;
import net.pi_guy.mod1.tags.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {


    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.RAW_FLUORITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.RAINBOW_WATCHER))
                .add(ModBlocks.getRK(ModBlocks.ALIEN_OIL_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.MYSTIC_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.TUNGSTEN_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.TUNGSTONIUM_CARBONATE))
                .add(ModBlocks.getRK(ModBlocks.TUNGSTEN_ORE))
                .add(ModBlocks.getRK(ModBlocks.OCEANIUM_ORE))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_FENCE))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_FENCE_GATE))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_DOOR))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_TRAPDOOR));

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.RAW_FLUORITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.ALIEN_OIL_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.TUNGSTEN_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.TUNGSTEN_ORE))

                .add(ModBlocks.getRK(ModBlocks.FLUORITE_FENCE))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_FENCE_GATE))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_WALL))

                .add(ModBlocks.getRK(ModBlocks.FLUORITE_DOOR))
                .add(ModBlocks.getRK(ModBlocks.FLUORITE_TRAPDOOR));

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.getRK(ModBlocks.RAINBOW_WATCHER))
                .add(ModBlocks.getRK(ModBlocks.TUNGSTONIUM_CARBONATE))
                .add(ModBlocks.getRK(ModBlocks.OCEANIUM_ORE));

        tag(ModTags.Blocks.NEEDS_FLUORITE_TOOL)
                .add(ModBlocks.getRK(ModBlocks.MYSTIC_BLOCK));

        tag(ModTags.Blocks.INCORRECT_FOR_FLUORITE_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL)
                .addTag(BlockTags.NEEDS_STONE_TOOL);


        tag(BlockTags.STAIRS).add(ModBlocks.getRK(ModBlocks.FLUORITE_STAIRS));
        tag(BlockTags.SLABS).add(ModBlocks.getRK(ModBlocks.FLUORITE_SLAB));
        tag(BlockTags.PRESSURE_PLATES).add(ModBlocks.getRK(ModBlocks.FLUORITE_PRESSURE_PLATE));
        tag(BlockTags.BUTTONS).add(ModBlocks.getRK(ModBlocks.FLUORITE_BUTTON));

        tag(BlockTags.FENCES).add(ModBlocks.getRK(ModBlocks.FLUORITE_FENCE));
        tag(BlockTags.FENCE_GATES).add(ModBlocks.getRK(ModBlocks.FLUORITE_FENCE_GATE));
        tag(BlockTags.WALLS).add(ModBlocks.getRK(ModBlocks.FLUORITE_WALL));

        tag(BlockTags.DOORS).add(ModBlocks.getRK(ModBlocks.FLUORITE_DOOR));
        tag(BlockTags.TRAPDOORS).add(ModBlocks.getRK(ModBlocks.FLUORITE_TRAPDOOR));

    }
}
