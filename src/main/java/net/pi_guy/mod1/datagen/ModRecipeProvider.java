package net.pi_guy.mod1.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.pi_guy.mod1.block.ModBlocks;
import net.pi_guy.mod1.item.ModItems;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                List<ItemLike> FLUORITE_SMELTABLES = List.of(ModItems.RAW_FLUORITE);
                List<ItemLike> ALIEN_SMELTABLES = List.of(ModBlocks.ALIEN_OIL_BLOCK);
                List<ItemLike> OCEANIUM_SMELTABLES = List.of(ModBlocks.OCEANIUM_ORE, ModItems.RAW_OCEANIUM);
                List<ItemLike> TUNGSTEN_SMELTABLES = List.of(ModBlocks.TUNGSTEN_ORE, ModItems.RAW_TUNGSTEN);


                oreSmelting(FLUORITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.FLUORITE,0.25f,200,"fluorite");
                oreSmelting(ALIEN_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.ALIEN_OIL,0.25f,200,"alien_oil");

                oreBlasting(FLUORITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.FLUORITE,0.25f,200,"fluorite");
                oreBlasting(ALIEN_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.ALIEN_OIL,0.25f,200,"alien_oil");
                //-----------------------------------------------------------------------------------------------------------------------------------------------
                oreSmelting(OCEANIUM_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.OCEANIUM_INGOT,0.25f,200,"oceanium");
                oreSmelting(TUNGSTEN_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.TUNGSTEN_INGOT,0.25f,200,"tungsten");

                oreBlasting(OCEANIUM_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.OCEANIUM_INGOT,0.25f,200,"oceanium");
                oreBlasting(TUNGSTEN_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,ModItems.TUNGSTEN_INGOT,0.25f,200,"tungsten");


                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.FLUORITE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_BLOCK);
                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.TUNGSTEN_INGOT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.TUNGSTEN_BLOCK);

                shaped(RecipeCategory.MISC, ModBlocks.RAW_FLUORITE_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', ModItems.RAW_FLUORITE)
                        .unlockedBy(getHasName(ModItems.RAW_FLUORITE), has(ModItems.RAW_FLUORITE))
                        .group("fluorite")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.RAW_FLUORITE,4)
                        .requires(ModBlocks.RAW_FLUORITE_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.RAW_FLUORITE_BLOCK), has(ModBlocks.RAW_FLUORITE_BLOCK))
                        .group("fluorite")
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.CHISEL)
                        .pattern(" F")
                        .pattern("S ")
                        .define('F',ModItems.FLUORITE)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .group("fluorite")
                        .save(output);

                stairBuilder(ModBlocks.FLUORITE_STAIRS, Ingredient.of(ModBlocks.FLUORITE_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.FLUORITE_BLOCK),has(ModBlocks.FLUORITE_BLOCK))
                        .group("fluorite")
                        .save(output);

                slab(RecipeCategory.BUILDING_BLOCKS,ModBlocks.FLUORITE_SLAB,ModBlocks.FLUORITE_BLOCK);

                buttonBuilder(ModBlocks.FLUORITE_BUTTON, Ingredient.of(ModItems.FLUORITE))
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .group("fluorite")
                        .save(output);

                fenceBuilder(ModBlocks.FLUORITE_FENCE, Ingredient.of(ModItems.FLUORITE))
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .group("fluorite")
                        .save(output);

                fenceGateBuilder(ModBlocks.FLUORITE_FENCE_GATE, Ingredient.of(ModItems.FLUORITE))
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .group("fluorite")
                        .save(output);

                doorBuilder(ModBlocks.FLUORITE_DOOR,Ingredient.of(ModItems.FLUORITE))
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .group("fluorite")
                        .save(output);

                trapdoorBuilder(ModBlocks.FLUORITE_TRAPDOOR,Ingredient.of(ModItems.FLUORITE))
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .group("fluorite")
                        .save(output);

                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_WALL, ModBlocks.FLUORITE_WALL);

                pressurePlate(ModBlocks.FLUORITE_PRESSURE_PLATE, ModItems.FLUORITE);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TUNGSTONIUM_CARBONATE)
                        .pattern("CCC")
                        .pattern("CTC")
                        .pattern("CCC")
                        .define('C',Items.COAL)
                        .define('T',ModBlocks.TUNGSTEN_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.TUNGSTEN_BLOCK), has(ModBlocks.TUNGSTEN_BLOCK))
                        .group("tungsten")
                        .save(output,"tungstonium_carbonate_from_coal");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TUNGSTONIUM_CARBONATE)
                        .pattern("CCC")
                        .pattern("CTC")
                        .pattern("CCC")
                        .define('C',Items.CHARCOAL)
                        .define('T',ModBlocks.TUNGSTEN_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.TUNGSTEN_BLOCK), has(ModBlocks.TUNGSTEN_BLOCK))
                        .group("tungsten")
                        .save(output,"tungstonium_carbonate_from_charcoal");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TUNGSTONIUM_CARBONATE,2)
                        .pattern("AAA")
                        .pattern("ATA")
                        .pattern("AAA")
                        .define('A',ModItems.ALIEN_OIL)
                        .define('T',ModBlocks.TUNGSTEN_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.TUNGSTEN_BLOCK), has(ModBlocks.TUNGSTEN_BLOCK))
                        .group("tungsten")
                        .save(output,"tunstonium_carbonate_from_alien_oil");
                shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_SWORD)
                        .pattern("F")
                        .pattern("F")
                        .pattern("S")
                        .define('F', ModItems.FLUORITE)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("fluorite")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_PICKAXE)
                        .pattern("FFF")
                        .pattern(" S ")
                        .pattern(" S ")
                        .define('F', ModItems.FLUORITE)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("fluorite")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_SHOVEL)
                        .pattern("F")
                        .pattern("S")
                        .pattern("S")
                        .define('F', ModItems.FLUORITE)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("fluorite")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_AXE)
                        .pattern("FF")
                        .pattern("SF")
                        .pattern("S ")
                        .define('F', ModItems.FLUORITE)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("fluorite")
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_HOE)
                        .pattern("FF")
                        .pattern("S ")
                        .pattern("S ")
                        .define('F', ModItems.FLUORITE)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("fluorite")
                        .save(output);

                shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_SPEAR)
                        .pattern("  F")
                        .pattern(" S ")
                        .pattern("S  ")
                        .define('F', ModItems.FLUORITE)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("fluorite")
                        .save(output);



            }
        };
    }

    @Override
    public String getName() {
        return "Mod-1 Recipes";
    }
}
