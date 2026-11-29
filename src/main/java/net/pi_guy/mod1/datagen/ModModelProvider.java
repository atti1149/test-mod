package net.pi_guy.mod1.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.pi_guy.mod1.block.ModBlocks;
import net.pi_guy.mod1.item.ModItems;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        //blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.RAW_FLUORITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.RAINBOW_WATCHER);
        blockModelGenerators.createTrivialCube(ModBlocks.ALIEN_OIL_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.MYSTIC_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.TUNGSTEN_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.TUNGSTONIUM_CARBONATE);
        blockModelGenerators.createTrivialCube(ModBlocks.TUNGSTEN_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.OCEANIUM_ORE);

        blockModelGenerators.family(ModBlocks.FLUORITE_BLOCK)
                .stairs(ModBlocks.FLUORITE_STAIRS)
                .slab(ModBlocks.FLUORITE_SLAB)
                .button(ModBlocks.FLUORITE_BUTTON)
                .pressurePlate(ModBlocks.FLUORITE_PRESSURE_PLATE);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.FLUORITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_FLUORITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ALIEN_OIL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHISEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STRAWBERRY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TOXIC_GOOP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.HEALTHY_GOOP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TUNGSTEN_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OCEANIUM_INGOT, ModelTemplates.FLAT_ITEM);
    }
}
