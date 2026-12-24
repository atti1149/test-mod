package net.pi_guy.mod1.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.pi_guy.mod1.Mod1;
import net.pi_guy.mod1.food.ModFoods;
import net.pi_guy.mod1.item.custom.ChiselItem;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {
    public static final Item FLUORITE = registerItem("fluorite", Item::new);
    public static final Item RAW_FLUORITE = registerItem("raw_fluorite", Item::new);

    public static final Item ALIEN_OIL = registerItem("alien_oil", properties -> new Item(properties.stacksTo(32)
            .component(DataComponents.COOKING_FUEL, new CookingFuel(new ResolvableInt.Constant(3200)
                    , ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)))){
        @Override
        public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display,
                                    Consumer<Component> builder, TooltipFlag tooltipFlag) {
            if (Minecraft.getInstance().hasShiftDown()){
                builder.accept(Component.translatable("tooltip.mod-1.alien_oil.shift_down"));
            } else {
                builder.accept(Component.translatable("tooltip.mod-1.alien_oil"));
            }
            super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
        }
    });



    public static final Item RAW_OCEANIUM = registerItem("raw_oceanium", Item::new);

    public static final Item RAW_TUNGSTEN = registerItem("raw_tungsten", Item::new);

    public static final Item TUNGSTEN_INGOT = registerItem("tungsten_ingot", Item::new);

    public static final Item OCEANIUM_INGOT = registerItem("oceanium_ingot", Item::new);


    //Advanced Items / tools
    public static final Item CHISEL=registerItem("chisel", properties -> new ChiselItem(properties.durability(32)));

    public static final Item FLUORITE_SWORD = registerItem("fluorite_sword",
            properties -> new Item(properties.sword(ModToolMaterials.FLUORITE,3,-2.4f)));

    public static final Item FLUORITE_PICKAXE = registerItem("fluorite_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolMaterials.FLUORITE,1,-2.8f)));

    public static final Item FLUORITE_SHOVEL = registerItem("fluorite_shovel",
            properties -> new Item(properties.shovel(ModToolMaterials.FLUORITE, 1.5F, -3.0f)));

    public static final Item FLUORITE_AXE = registerItem("fluorite_axe",
            properties -> new Item(properties.axe(ModToolMaterials.FLUORITE, 6F, -3.2f)));

    public static final Item FLUORITE_HOE = registerItem("fluorite_hoe",
            properties -> new Item(properties.hoe(ModToolMaterials.FLUORITE, 0F, -3.0f)));

    public static final Item FLUORITE_SPEAR = registerItem("fluorite_spear",
            properties -> new Item(properties.spear(ModToolMaterials.FLUORITE, 0.95F, 0.95F, 0.6F,
                    2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F)));

    //Foods
    public static final Item STRAWBERRY = registerItem("strawberry", properties -> new Item(properties
            .food(ModFoods.STRAWBERRY, ModFoods.STRAWBERRY_CONSUMABLE)));

    public static final Item TOXIC_GOOP = registerItem("toxic_goop",properties -> new Item(properties
            .food(ModFoods.TOXIC_GOOP, ModFoods.TOXIC_GOOP_CONSUMABLE)) {
        @Override
        public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
            builder.accept(Component.translatable("tooltip.mod-1.toxic_goop"));
            super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
        }
    });

    public static final Item HEALTHY_GOOP = registerItem("healthy_goop", properties -> new Item(properties
            .food(ModFoods.HEALTHY_GOOP, ModFoods.HEALTHY_GOOP_CONSUMABLE)));

    //Helper Methods

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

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
