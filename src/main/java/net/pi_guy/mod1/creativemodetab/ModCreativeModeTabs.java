package net.pi_guy.mod1.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.pi_guy.mod1.Mod1;
import net.pi_guy.mod1.item.ModItems;

public class ModCreativeModeTabs {
    public static final CreativeModeTab FLUORITE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Mod1.MOD_ID,"fluorite_items"),
            FabricCreativeModeTab.builder().icon(()->new ItemStack(ModItems.FLUORITE))
                    .title(Component.translatable("creativemodetab.mod-1.fluorite_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.FLUORITE);
                        output.accept(ModItems.RAW_FLUORITE);

                    })
                .build());


    public static void registerModCreativeModeTabs(){
        Mod1.LOGGER.info("Registering Creative Mod Tabs for"+ Mod1.MOD_ID);

    }
}
