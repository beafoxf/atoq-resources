package atoq.atoq;

import atoq.atoq.creativemodetab.ModCreativeModeTabs;
import atoq.atoq.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.WorldVersion;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AtoqResources implements ModInitializer {
	public static final String MOD_ID = "atoq";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final SimpleParticleType VERTICAL_WIND = FabricParticleTypes.simple();
	public static final SimpleParticleType SECOND_VERTICAL_WIND = FabricParticleTypes.simple();
	public static final SimpleParticleType BURST_WIND = FabricParticleTypes.simple();
	public static final SimpleParticleType BIG_WIND = FabricParticleTypes.simple();
	public static final SimpleParticleType SECOND_BIG_WIND = FabricParticleTypes.simple();

	public static final SimpleParticleType SHULK_INHALE = FabricParticleTypes.simple();

	public static final SimpleParticleType SLEEPY = FabricParticleTypes.simple();

	public static final SimpleParticleType FEATHER = FabricParticleTypes.simple();

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModItems.registerModItems();

		LOGGER.info("* You hear distant screams, they're reassuring.");

		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "vertical_wind"), VERTICAL_WIND);
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "burst_wind"), BURST_WIND);
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "big_wind"), BIG_WIND);
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "second_vertical_wind"), SECOND_VERTICAL_WIND);
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "second_big_wind"), SECOND_BIG_WIND);

		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "shulk_inhale"), SHULK_INHALE);

		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "sleepy"), SLEEPY);

		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(AtoqResources.MOD_ID, "feather"), FEATHER);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
