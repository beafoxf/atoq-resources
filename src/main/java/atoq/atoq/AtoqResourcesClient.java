package atoq.atoq;

import atoq.atoq.particle.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.minecraft.client.particle.HeartParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.PlayerCloudParticle;

public class AtoqResourcesClient implements ClientModInitializer {
    public void onInitializeClient() {
        ParticleProviderRegistry.getInstance().register(AtoqResources.VERTICAL_WIND, VerticalWindParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(AtoqResources.BURST_WIND, PlayerCloudParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(AtoqResources.BIG_WIND, BigWindParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(AtoqResources.SECOND_VERTICAL_WIND, VerticalWindParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(AtoqResources.SECOND_BIG_WIND, SecondBigWindParticle.Provider::new);

        ParticleProviderRegistry.getInstance().register(AtoqResources.SHULK_INHALE, ShulkInhaleParticle.Provider::new);

        ParticleProviderRegistry.getInstance().register(AtoqResources.SLEEPY, HeartParticle.AngryVillagerProvider::new);

        ParticleProviderRegistry.getInstance().register(AtoqResources.FEATHER, FeatherParticle.FeatherProvider::new);
    }
}
