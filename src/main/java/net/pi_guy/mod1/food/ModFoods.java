package net.pi_guy.mod1.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties STRAWBERRY = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).build();

    public static final Consumable STRAWBERRY_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1f).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST,200),0.01f)).build();


    public static final FoodProperties TOXIC_GOOP = new FoodProperties.Builder().nutrition(1).saturationModifier(0f).build();

    public static final Consumable TOXIC_GOOP_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(5f).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.POISON, 20000))).build();


    public static final FoodProperties HEALTHY_GOOP= new FoodProperties.Builder().nutrition(10).saturationModifier(10f).build();

    public static final Consumable HEALTHY_GOOP_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 60))).build();
}
