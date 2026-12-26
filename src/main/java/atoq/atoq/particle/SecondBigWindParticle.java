package atoq.atoq.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

import static java.lang.Math.random;

@Environment(EnvType.CLIENT)
public class SecondBigWindParticle extends SingleQuadParticle {
    private final SpriteSet sprites;
    private final double rand;

    protected SecondBigWindParticle(final ClientLevel level, final double x, final double y, final double z, final double size, final SpriteSet sprites, final double rand) {
        super(level, x, y, z, (double) 0.0F, (double) 0.0F, (double) 0.0F, sprites.first());
        this.rand = rand;
        this.xd *= (double) 0.01F;
        this.yd *= (double) 0.01F;
        this.zd *= (double) 0.01F;
        this.yd += 1;
        this.lifetime = 60;
        this.hasPhysics = false;
        this.quadSize = (float) (3 + random());
        this.alpha = (float) (random());
        if (this.alpha <= 0.5f) {
            this.alpha = 0.6f;
        }
        this.sprites = sprites;
        this.setSpriteFromAge(sprites);
    }

    public Layer getLayer() { return Layer.TRANSLUCENT; }

    public int getLightCoords(final float a) {
        return 15728880;
    }

    public void tick(){
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.y += 0.4 + this.rand;
        if (this.alpha <= 0.1f) {
            this.remove();
        } else {
            this.alpha -= 0.01f;
        }
        if (this.age++ >= this.lifetime) {
            this.remove();
        } else {
            this.setSpriteFromAge(this.sprites);
        }
    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(final SpriteSet sprites) { this.sprites = sprites; }

        public Particle createParticle(final SimpleParticleType options, final ClientLevel level, final double x, final double y, final double z, final double xAux, final double yAux, final double zAux, final RandomSource random) {
            return new SecondBigWindParticle(level, x, y, z, xAux, this.sprites, random());
        }
    }
}
