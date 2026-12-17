package com.gildorymrp.underdark;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.generator.WorldInfo;
import org.bukkit.util.noise.SimplexOctaveGenerator;
/** Paper 1.21.1 port: byte[][] generateBlockSections replaced by generateNoise/ChunkData, terrain logic kept. */
public class UnderdarkGenerator extends ChunkGenerator {
    private final Underdark plugin;
    public UnderdarkGenerator(Underdark plugin) { this.plugin = plugin; }
    @Override public List<BlockPopulator> getDefaultPopulators(World world) {
        List<BlockPopulator> populators = new ArrayList<>();
        populators.add(new OrePopulator(world.getSeed()));
        if (plugin.getConfig().getBoolean("worlds." + world.getName() + ".caves-enabled", true)) populators.add(new CavePopulator());
        if (plugin.getConfig().getBoolean("worlds." + world.getName() + ".ridges-enabled", true)) populators.add(new RidgePopulator());
        return populators;
    }
    @Override public void generateNoise(WorldInfo world, Random random, int chunkX, int chunkZ, ChunkData chunk) {
        int max = world.getMaxHeight();
        SimplexOctaveGenerator octave = new SimplexOctaveGenerator(world.getSeed(), 4);
        SimplexOctaveGenerator noise = new SimplexOctaveGenerator(world.getSeed(), 8);
        octave.setScale(1 / 64.0); noise.setScale(1 / 16.0);
        int highBridgeX = random.nextInt(13) + 3, highBridgeZ = random.nextInt(13) + 3;
        int lowBridgeX = random.nextInt(13) + 3, lowBridgeZ = random.nextInt(13) + 3;
        for (int x = 0; x < 16; x++) for (int z = 0; z < 16; z++) {
            chunk.setBlock(x, world.getMinHeight(), z, Material.BEDROCK);
            chunk.setBlock(x, max - 1, z, Material.BEDROCK);
            double floorNoise = octave.noise(x + chunkX * 16, z + chunkZ * 16, 0.5, 0.5) * 64;
            double ceilingNoise = Math.abs(octave.noise(x + chunkX * 16, z + chunkZ * 16, 0.5, 0.5)) * 128;
            double bridgeNoise = noise.noise(x + chunkX * 16, z + chunkZ * 16, 0.5, 0.5) * 50 + 50;
            for (int y = world.getMinHeight() + 1; y < 64; y++) chunk.setBlock(x, y, z, Material.LAVA);
            if (bridgeNoise >= 35) {
                if ((x > highBridgeX - 3 && x <= highBridgeX) || (z > highBridgeZ - 3 && z <= highBridgeZ)) chunk.setBlock(x, 92, z, Material.STONE_BRICKS);
                if ((x > highBridgeX - 3 && x <= highBridgeX) && (z > highBridgeZ - 3 && z <= highBridgeZ))
                    for (int y = world.getMinHeight() + 1; y < 92; y++) chunk.setBlock(x, y, z, Material.STONE_BRICKS);
                if ((x > lowBridgeX - 3 && x <= lowBridgeX) || (z > lowBridgeZ - 3 && z <= lowBridgeZ)) chunk.setBlock(x, 84, z, Material.STONE_BRICKS);
                if ((x > lowBridgeX - 3 && x <= lowBridgeX) && (z > lowBridgeZ - 3 && z <= lowBridgeZ))
                    for (int y = world.getMinHeight() + 1; y < 84; y++) chunk.setBlock(x, y, z, Material.STONE_BRICKS);
            }
            for (int y = world.getMinHeight() + 1; y < 64 + floorNoise; y++)
                if (y <= 92 && ((x <= 12 && z <= 12) || y <= 84 || y >= 88)) chunk.setBlock(x, y, z, Material.STONE);
            for (int y = max - 2; y > max - ceilingNoise && y > 100; y--) chunk.setBlock(x, y, z, Material.STONE);
        }
    }
    @Override public boolean shouldGenerateNoise() { return true; }
    @Override public boolean shouldGenerateSurface() { return false; }
    @Override public boolean shouldGenerateBedrock() { return false; }
    @Override public boolean shouldGenerateCaves() { return false; }
    @Override public boolean shouldGenerateDecorations() { return false; }
    @Override public boolean shouldGenerateMobs() { return false; }
    @Override public boolean shouldGenerateStructures() { return false; }
}
