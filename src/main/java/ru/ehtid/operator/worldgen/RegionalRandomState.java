package ru.ehtid.operator.worldgen;

import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

/** Creates an isolated noise state without changing the active world's state. */
public final class RegionalRandomState {
    private RegionalRandomState() {}

    public static RandomState create(HolderGetter<NormalNoise> noises,
                                     NoiseGeneratorSettings settings,
                                     long worldSeed, String dimension,
                                     int regionX, int regionZ, long epoch) {
        long seed = RegionSeed.derive(worldSeed, dimension, regionX, regionZ, epoch);
        return RandomState.create(noises, seed, settings);
    }
}
