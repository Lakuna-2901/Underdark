package com.gildorymrp.underdark;
import java.util.Arrays;
import java.util.Random;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.LimitedRegion;
import org.bukkit.generator.WorldInfo;
public class RidgePopulator extends BlockPopulator {
    @Override public void populate(WorldInfo world, Random random, int chunkX, int chunkZ, LimitedRegion region) {
        int baseX = chunkX * 16, baseZ = chunkZ * 16, max = world.getMaxHeight();
        byte[] heights = new byte[256]; int i = 0;
        for (int x = baseX; x < baseX + 16; x++) for (int z = baseZ; z < baseZ + 16; z++) {
            int y = max - 1, height = 0;
            while (y > world.getMinHeight() && region.isInRegion(x, y, z) && region.getType(x, y, z) != Material.AIR) { y--; height++; }
            heights[i++] = (byte) Math.min(height, 127);
        }
        Arrays.sort(heights);
        int median = heights[heights.length / 2];
        addEdge(region, max - median, baseX, baseZ, 3);
    }
    private void addEdge(LimitedRegion region, int y, int baseX, int baseZ, int blocks) {
        if (y < 0 || blocks < 0) return;
        for (int x = baseX; x < baseX + 16; x++) for (int z = baseZ; z < baseZ + 16; z++) {
            if (!region.isInRegion(x, y, z)) continue;
            boolean stoneNear = region.getType(x, y, z) == Material.STONE;
            for (BlockFace f : new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST}) {
                int nx = x + f.getModX(), nz = z + f.getModZ();
                if (region.isInRegion(nx, y, nz) && region.getType(nx, y, nz) == Material.STONE) stoneNear = true;
            }
            if (stoneNear) region.setType(x, y, z, Material.BEDROCK);
        }
        for (int x = baseX; x < baseX + 16; x++) for (int z = baseZ; z < baseZ + 16; z++)
            if (region.isInRegion(x, y, z) && region.getType(x, y, z) == Material.BEDROCK) region.setType(x, y, z, Material.STONE);
        if (blocks > 0) addEdge(region, y, baseX, baseZ, blocks - 1);
    }
}
