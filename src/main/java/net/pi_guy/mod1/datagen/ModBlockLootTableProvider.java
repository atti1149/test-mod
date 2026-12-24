package net.pi_guy.mod1.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.UniformContainerBase;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.pi_guy.mod1.block.ModBlocks;
import net.pi_guy.mod1.item.ModItems;
import net.pi_guy.mod1.tags.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {

    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.FLUORITE_BLOCK);
        dropSelf(ModBlocks.RAINBOW_WATCHER);
        dropSelf(ModBlocks.MYSTIC_BLOCK);
        dropSelf(ModBlocks.TUNGSTEN_BLOCK);
        dropSelf(ModBlocks.TUNGSTONIUM_CARBONATE);

        add(ModBlocks.RAW_FLUORITE_BLOCK, createMultipleOreDrops(ModBlocks.RAW_FLUORITE_BLOCK, ModItems.RAW_FLUORITE, 3, 5));
        add(ModBlocks.ALIEN_OIL_BLOCK, createMultipleOreDrops(ModBlocks.ALIEN_OIL_BLOCK, ModItems.ALIEN_OIL, 4, 6));
        add(ModBlocks.TUNGSTEN_ORE, createMultipleOreDrops(ModBlocks.TUNGSTEN_ORE, ModItems.RAW_TUNGSTEN, 1, 3));
        add(ModBlocks.OCEANIUM_ORE, createMultipleOreDrops(ModBlocks.OCEANIUM_ORE, ModItems.RAW_OCEANIUM, 1, 2));

        dropSelf(ModBlocks.FLUORITE_STAIRS);
        add(ModBlocks.FLUORITE_SLAB, this::createSlabItemTable);

        dropSelf(ModBlocks.FLUORITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.FLUORITE_BUTTON);

        dropSelf(ModBlocks.FLUORITE_FENCE);
        dropSelf(ModBlocks.FLUORITE_FENCE_GATE);
        dropSelf(ModBlocks.FLUORITE_WALL);

        dropSelf(ModBlocks.FLUORITE_TRAPDOOR);
        add(ModBlocks.FLUORITE_DOOR, this::createDoorTable);


    }

    public LootTable.Builder createMultipleOreDrops(final Block block, Item item, int minDrops, int maxDrops) {
        return this.createSilkTouchDispatchTable(block, (LootPoolEntryContainer.Builder)this.applyExplosionDecay(
                block, ((UniformContainerBase.Builder)LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(minDrops, maxDrops))))
                        .apply(ApplyBonusCount.addOreBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }
}
