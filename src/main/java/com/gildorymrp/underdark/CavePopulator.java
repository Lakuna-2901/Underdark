package com.gildorymrp.underdark;
import java.util.Random;
import org.bukkit.Material;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.LimitedRegion;
import org.bukkit.generator.WorldInfo;
import org.bukkit.util.noise.SimplexOctaveGenerator;
public class CavePopulator extends BlockPopulator {
    @Override public void populate(WorldInfo world, Random random, int chunkX, int chunkZ, LimitedRegion region) {
        SimplexOctaveGenerator noise = new SimplexOctaveGenerator(world.getSeed(), 8);
        noise.setScale(1 / 32.0);
        int max = world.getMaxHeight();
        for (int x = chunkX * 16; x < chunkX * 16 + 16; x++)
            for (int z = chunkZ * 16; z < chunkZ * 16 + 16; z++) {
                int depth = (int) Math.abs(noise.noise(x, z, 0.5, 0.5) * 4);
                for (int y = max - 32 - depth; y < max - 32 + depth; y++)
                    if (region.isInRegion(x, y, z) && region.getType(x, y, z) != Material.AIR) region.setType(x, y, z, Material.AIR);
            }
    }
}
