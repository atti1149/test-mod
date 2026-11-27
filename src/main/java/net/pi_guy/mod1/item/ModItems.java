package net.pi_guy.mod1.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.pi_guy.mod1.Mod1;
import net.pi_guy.mod1.item.custom.ChiselItem;

import java.util.function.Function;

public class ModItems {
    public static final Item FLUORITE = registerItem("fluorite", Item::new);
    public static final Item RAW_FLUORITE = registerItem("raw_fluorite", Item::new);
    public static final Item ALIEN_OIL = registerItem("alien_oil", Item::new);

    //Advanced Items
    public static final Item CHISEL=registerItem("chisel", properties -> new ChiselItem(properties.durability(32)));


    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Mod1.MOD_ID,name)))));
    }

    public static void registerModItems(){
        Mod1.LOGGER.info("Register Mod Items for:" + Mod1.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(FLUORITE);
            output.accept(RAW_FLUORITE);
            output.accept(ALIEN_OIL);
        });
    }
}
