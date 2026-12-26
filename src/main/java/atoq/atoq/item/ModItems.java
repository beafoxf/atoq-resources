package atoq.atoq.item;

import atoq.atoq.AtoqResources;
import atoq.atoq.food.ModFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;

import java.util.function.Function;



public class ModItems {



    public static final Item ATOQOIN = registerItem("atoqoin", properties -> new Item(properties
            .food(ModFoods.ATOQOIN)), new Item.Properties());
    public static final Item COPPER_ATOQOIN = registerItem("copper_atoqoin", properties -> new Item(properties
            .food(ModFoods.COPPER_ATOQOIN)), new Item.Properties());
    public static final Item DIAMOND_ATOQOIN = registerItem("diamond_atoqoin", properties -> new Item(properties
            .food(ModFoods.DIAMOND_ATOQOIN)), new Item.Properties());
    public static final Item NETHERITE_ATOQOIN = registerItem("netherite_atoqoin", properties -> new Item(properties
            .food(ModFoods.NETHERITE_ATOQOIN)), new Item.Properties());

    public static final Item VAPOR_COIN = registerItem("vapor_coin", Item::new, new Item.Properties());
    public static final Item CRIMSON_COIN = registerItem("crimson_coin", Item::new, new Item.Properties());
    public static final Item FROSTY_COIN = registerItem("frosty_coin", Item::new, new Item.Properties());

    public static final Item DEVILLED_BUTTERFLY = registerItem("devilled_butterfly", Item::new, new Item.Properties().rarity(Rarity.RARE));

    public static final Item ZOMBIE_DOLL = registerItem("zombie_doll", Item::new, new Item.Properties());
    public static final Item HUSK_DOLL = registerItem("husk_doll", Item::new, new Item.Properties());
    public static final Item DROWNED_DOLL = registerItem("drowned_doll", Item::new, new Item.Properties());
    public static final Item ZOMBIFIED_PIGLIN_DOLL = registerItem("zombified_piglin_doll", Item::new, new Item.Properties());
    public static final Item SKELETON_DOLL = registerItem("skeleton_doll", Item::new, new Item.Properties());
    public static final Item STRAY_DOLL = registerItem("stray_doll", Item::new, new Item.Properties());
    public static final Item BOGGED_DOLL = registerItem("bogged_doll", Item::new, new Item.Properties());
    public static final Item PARCHED_DOLL = registerItem("parched_doll", Item::new, new Item.Properties());
    public static final Item WITHER_SKELETON_DOLL = registerItem("wither_skeleton_doll", Item::new, new Item.Properties());
    public static final Item WARDEN_DOLL = registerItem("warden_doll", Item::new, new Item.Properties());
    public static final Item PLAYER_DOLL = registerItem("player_doll", Item::new, new Item.Properties());

    public static final Item GOLDEN_CROSS = registerItem("golden_cross", Item::new, new Item.Properties());

    public static final Item CUTLASS = registerItem("cutlass", Item::new, new Item.Properties().sword(ToolMaterial.DIAMOND, 3.0F, -2.4F));
    public static final Item PIRATE_HAT = registerItem("pirate_hat", Item::new, new Item.Properties().equippable(EquipmentSlot.HEAD).stacksTo(1));

    public static final Item TOTEM_VESSEL = registerItem("totem_vessel", Item::new, new Item.Properties().stacksTo(1));

    public static final Item GOLDEN_STEAK = registerItem("golden_steak", properties -> new Item(properties
            .food(ModFoods.GOLDEN_STEAK, ModFoods.GOLDEN_STEAK_EFFECTS)), new Item.Properties());
    public static final Item ENCHANTED_GOLDEN_STEAK = registerItem("enchanted_golden_steak", properties -> new Item(properties
            .food(ModFoods.ENCHANTED_GOLDEN_STEAK, ModFoods.ENCHANTED_GOLDEN_STEAK_EFFECTS)), new Item.Properties().rarity(Rarity.RARE).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));

    public static final Item GOLDEN_PUFFERFISH = registerItem("golden_pufferfish", properties -> new Item(properties
            .food(ModFoods.GOLDEN_PUFFERFISH, ModFoods.GOLDEN_PUFFERFISH_EFFECTS)), new Item.Properties());
    public static final Item ENCHANTED_GOLDEN_PUFFERFISH = registerItem("enchanted_golden_pufferfish", properties -> new Item(properties
            .food(ModFoods.ENCHANTED_GOLDEN_PUFFERFISH, ModFoods.ENCHANTED_GOLDEN_PUFFERFISH_EFFECTS)), new Item.Properties().rarity(Rarity.RARE).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));

    public static final Item WARPED_MEDICINE = registerItem("warped_medicine", properties -> new Item(properties
            .food(ModFoods.WARPED_MEDICINE)), new Item.Properties());

    public static final Item SOL_ICON = registerItem("sol_icon", Item::new, new Item.Properties().rarity(Rarity.RARE));
    public static final Item LUNE_ICON = registerItem("lune_icon", Item::new, new Item.Properties().rarity(Rarity.RARE));
    public static final Item BUG_SOUP = registerItem("bug_soup", Item::new, new Item.Properties().rarity(Rarity.EPIC));

    public static final Item SOUL = registerItem("soul", Item::new, new Item.Properties().rarity(Rarity.RARE));

    public static final Item DONT_LOOK = registerItem("dont_look", Item::new, new Item.Properties());

    public static final Item FELINE_ORB = registerItem("feline_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item MERLING_ORB = registerItem("merling_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item PHANTOM_ORB = registerItem("phantom_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item SHULK_ORB = registerItem("shulk_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item BLAZEBORN_ORB = registerItem("blazeborn_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item ELYTRIAN_ORB = registerItem("elytrian_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item ENDERIAN_ORB = registerItem("enderian_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item AVIAN_ORB = registerItem("avian_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item ARACHNID_ORB = registerItem("arachnid_orb", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item ORB_OF_NO_ORIGIN = registerItem("orb_of_no_origin", Item::new, new Item.Properties().rarity(Rarity.RARE).stacksTo(1));
    public static final Item ORB_OF_ABSOLUTE_CHOICE = registerItem("orb_of_absolute_choice", Item::new, new Item.Properties().rarity(Rarity.EPIC).stacksTo(1));

    private static Item registerItem(String name, Function<Item.Properties, Item> function, Item.Properties properties) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, name),
                function.apply(properties.setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, name)))));
    }

    public static void registerModItems() {
        AtoqResources.LOGGER.info("Registering mod items for " + AtoqResources.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.insertAfter(Items.COOKED_BEEF, GOLDEN_STEAK);
            fabricCreativeModeTabOutput.insertAfter(GOLDEN_STEAK, ENCHANTED_GOLDEN_STEAK);
            fabricCreativeModeTabOutput.insertAfter(Items.PUFFERFISH, GOLDEN_PUFFERFISH);
            fabricCreativeModeTabOutput.insertAfter(GOLDEN_PUFFERFISH, ENCHANTED_GOLDEN_PUFFERFISH);
            fabricCreativeModeTabOutput.insertBefore(Items.MUSHROOM_STEW, WARPED_MEDICINE);
        });
    }
}
