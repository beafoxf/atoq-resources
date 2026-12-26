package atoq.atoq.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.List;

public class ModFoods {
    public static final FoodProperties GOLDEN_STEAK = new FoodProperties.Builder().nutrition(4).saturationModifier(1.2F).alwaysEdible().build();
    public static final Consumable GOLDEN_STEAK_EFFECTS = Consumables.defaultFood()
            .consumeSeconds(1.6F).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.REGENERATION, 100, 1), new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0)))).build();

    public static final FoodProperties ENCHANTED_GOLDEN_STEAK = new FoodProperties.Builder().nutrition(4).saturationModifier(1.2F).alwaysEdible().build();
    public static final Consumable ENCHANTED_GOLDEN_STEAK_EFFECTS = Consumables.defaultFood()
            .consumeSeconds(1.6F).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.REGENERATION, 100, 1), new MobEffectInstance(MobEffects.RESISTANCE, 6000, 0), new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0), new MobEffectInstance(MobEffects.ABSORPTION, 2400, 3)))).build();


    public static final FoodProperties GOLDEN_PUFFERFISH = new FoodProperties.Builder().nutrition(4).saturationModifier(1.2F).alwaysEdible().build();
    public static final Consumable GOLDEN_PUFFERFISH_EFFECTS = Consumables.defaultFood()
            .consumeSeconds(1.6F).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.REGENERATION, 100, 1), new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0)))).build();

    public static final FoodProperties ENCHANTED_GOLDEN_PUFFERFISH = new FoodProperties.Builder().nutrition(4).saturationModifier(1.2F).alwaysEdible().build();
    public static final Consumable ENCHANTED_GOLDEN_PUFFERFISH_EFFECTS = Consumables.defaultFood()
            .consumeSeconds(1.6F).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.REGENERATION, 100, 1), new MobEffectInstance(MobEffects.RESISTANCE, 6000, 0), new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0), new MobEffectInstance(MobEffects.ABSORPTION, 2400, 3)))).build();

    public static final FoodProperties WARPED_MEDICINE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.4F).alwaysEdible().build();

    public static final FoodProperties COPPER_ATOQOIN = new FoodProperties.Builder().nutrition(2).saturationModifier(0.6F).alwaysEdible().build();
    public static final FoodProperties ATOQOIN = new FoodProperties.Builder().nutrition(4).saturationModifier(1.2F).alwaysEdible().build();
    public static final FoodProperties DIAMOND_ATOQOIN = new FoodProperties.Builder().nutrition(8).saturationModifier(1.4F).alwaysEdible().build();
    public static final FoodProperties NETHERITE_ATOQOIN = new FoodProperties.Builder().nutrition(16).saturationModifier(1.8F).alwaysEdible().build();
}
