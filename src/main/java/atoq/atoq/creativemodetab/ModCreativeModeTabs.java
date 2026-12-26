package atoq.atoq.creativemodetab;

import atoq.atoq.AtoqResources;
import atoq.atoq.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab ATOQ_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "atoq_tab"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TOTEM_VESSEL))
                    .title(Component.translatable("creativemodetab.atoqresources.atoq_tab"))
                    .displayItems((parameters, output) -> {
                      output.accept(ModItems.COPPER_ATOQOIN);
                      output.accept(ModItems.ATOQOIN);
                      output.accept(ModItems.DIAMOND_ATOQOIN);
                      output.accept(ModItems.NETHERITE_ATOQOIN);
                      output.accept(ModItems.CRIMSON_COIN);
                      output.accept(ModItems.VAPOR_COIN);
                      output.accept(ModItems.FROSTY_COIN);
                      output.accept(ModItems.TOTEM_VESSEL);
                      output.accept(ModItems.DEVILLED_BUTTERFLY);
                      output.accept(ModItems.ZOMBIE_DOLL);
                      output.accept(ModItems.HUSK_DOLL);
                      output.accept(ModItems.DROWNED_DOLL);
                      output.accept(ModItems.ZOMBIFIED_PIGLIN_DOLL);
                      output.accept(ModItems.SKELETON_DOLL);
                      output.accept(ModItems.STRAY_DOLL);
                      output.accept(ModItems.BOGGED_DOLL);
                      output.accept(ModItems.PARCHED_DOLL);
                      output.accept(ModItems.WITHER_SKELETON_DOLL);
                      output.accept(ModItems.WARDEN_DOLL);
                      output.accept(ModItems.PLAYER_DOLL);
                      output.accept(ModItems.GOLDEN_CROSS);
                      output.accept(ModItems.GOLDEN_STEAK);
                      output.accept(ModItems.ENCHANTED_GOLDEN_STEAK);
                      output.accept(ModItems.GOLDEN_PUFFERFISH);
                      output.accept(ModItems.ENCHANTED_GOLDEN_PUFFERFISH);
                      output.accept(ModItems.WARPED_MEDICINE);
                      output.accept(ModItems.BUG_SOUP);
                      output.accept(ModItems.CUTLASS);
                      output.accept(ModItems.PIRATE_HAT);
                      output.accept(ModItems.SOUL);
                      output.accept(ModItems.FELINE_ORB);
                      output.accept(ModItems.MERLING_ORB);
                      output.accept(ModItems.PHANTOM_ORB);
                      output.accept(ModItems.SHULK_ORB);
                      output.accept(ModItems.BLAZEBORN_ORB);
                      output.accept(ModItems.ELYTRIAN_ORB);
                      output.accept(ModItems.ENDERIAN_ORB);
                      output.accept(ModItems.AVIAN_ORB);
                      output.accept(ModItems.ARACHNID_ORB);
                      output.accept(ModItems.ORB_OF_NO_ORIGIN);
                      output.accept(ModItems.ORB_OF_ABSOLUTE_CHOICE);

                    }).build());

    public static void registerModCreativeModeTabs() {
        AtoqResources.LOGGER.info("Registering creative mode tabs for " + AtoqResources.MOD_ID);
    }
}
