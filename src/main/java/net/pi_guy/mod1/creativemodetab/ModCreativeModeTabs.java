package net.pi_guy.mod1.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.pi_guy.mod1.Mod1;
import net.pi_guy.mod1.block.ModBlocks;
import net.pi_guy.mod1.item.ModItems;

public class ModCreativeModeTabs {
    public static final CreativeModeTab FLUORITE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Mod1.MOD_ID,"fluorite_items"),
            FabricCreativeModeTab.builder().icon(()->new ItemStack(ModItems.FLUORITE))
                    .title(Component.translatable("creativemodetab.mod-1.fluorite_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.FLUORITE);
                        output.accept(ModItems.RAW_FLUORITE);
                        output.accept(ModItems.TUNGSTEN_INGOT);
                        output.accept(ModItems.OCEANIUM_INGOT);
                        output.accept(ModItems.ALIEN_OIL);
                        output.accept(ModItems.CHISEL);
                        output.accept(ModItems.RAW_OCEANIUM);
                        output.accept(ModItems.RAW_TUNGSTEN);

                    })
                .build());
    public static final CreativeModeTab FLUORITE_TOOL_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Mod1.MOD_ID,"fluorite_tools"),
            FabricCreativeModeTab.builder().icon(()->new ItemStack(ModItems.FLUORITE))
                    .title(Component.translatable("creativemodetab.mod-1.fluorite_tools"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.FLUORITE_AXE);
                        output.accept(ModItems.FLUORITE_PICKAXE);
                        output.accept(ModItems.FLUORITE_HOE);
                        output.accept(ModItems.FLUORITE_SHOVEL);
                        output.accept(ModItems.FLUORITE_SPEAR);
                        output.accept(ModItems.FLUORITE_SWORD);
                    })
                    .build());
    public static final CreativeModeTab FLUORITE_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Mod1.MOD_ID,"fluorite_blocks"),
            FabricCreativeModeTab.builder().icon(()->new ItemStack(ModBlocks.FLUORITE_BLOCK))
                    .title(Component.translatable("creativemodetab.mod-1.fluorite_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.FLUORITE_BLOCK);
                        output.accept(ModBlocks.RAW_FLUORITE_BLOCK);
                        output.accept(ModBlocks.RAINBOW_WATCHER);
                        output.accept(ModBlocks.ALIEN_OIL_BLOCK);
                        output.accept(ModBlocks.TUNGSTEN_BLOCK);
                        output.accept(ModBlocks.TUNGSTONIUM_CARBONATE);

                        output.accept(ModBlocks.TUNGSTEN_ORE);
                        output.accept(ModBlocks.OCEANIUM_ORE);

                        output.accept(ModBlocks.FLUORITE_FENCE);
                        output.accept(ModBlocks.FLUORITE_FENCE_GATE);
                        output.accept(ModBlocks.FLUORITE_WALL);

                        output.accept(ModBlocks.MYSTIC_BLOCK);

                        output.accept(ModBlocks.FLUORITE_SLAB);
                        output.accept(ModBlocks.FLUORITE_STAIRS);

                        output.accept(ModBlocks.FLUORITE_BUTTON);
                        output.accept(ModBlocks.FLUORITE_PRESSURE_PLATE);

                        output.accept(ModBlocks.FLUORITE_DOOR);
                        output.accept(ModBlocks.FLUORITE_TRAPDOOR);
                    })
                    .build());
    public static final CreativeModeTab FLUORITE_FOOD_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Mod1.MOD_ID,"fluorite_foods"),
            FabricCreativeModeTab.builder().icon(()->new ItemStack(ModItems.STRAWBERRY))
                    .title(Component.translatable("creativemodetab.mod-1.fluorite_foods"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.STRAWBERRY);
                        output.accept(ModItems.HEALTHY_GOOP);
                        output.accept(ModItems.TOXIC_GOOP);
                    })
                    .build());


    public static void registerModCreativeModeTabs(){
        Mod1.LOGGER.info("Registering Creative Mod Tabs for"+ Mod1.MOD_ID);

    }
}
