package com.gildorymrp.underdark;

import java.util.Random;

import org.bukkit.Material;
import org.bukkit.generator.LimitedRegion;
import org.bukkit.generator.WorldInfo;
import org.bukkit.generator.BlockPopulator;

public class OrePopulator extends BlockPopulator {
	
	private Random random;
	
	public OrePopulator(long seed) {
		this.random = new Random(seed);
	}
	
	private void createPocket(LimitedRegion region, Material oreType, int size, int x, int y, int z) {
		float f = this.random.nextFloat() * 3.141593F;

		double d1 = x + 8 + Math.sin(f) * size / 8.0F;
		double d2 = x + 8 - Math.sin(f) * size / 8.0F;
		double d3 = z + 8 + Math.cos(f) * size / 8.0F;
		double d4 = z + 8 - Math.cos(f) * size / 8.0F;

		double d5 = y + this.random.nextInt(3) - 2;
		double d6 = y + this.random.nextInt(3) - 2;

		for (int i = 0; i <= size; i++) {
			double d7 = d1 + (d2 - d1) * i / size;
			double d8 = d5 + (d6 - d5) * i / size;
			double d9 = d3 + (d4 - d3) * i / size;

			double d10 = this.random.nextDouble() * size / 16.0D;
			double d11 = (Math.sin(i * 3.141593F / size) + 1.0F) * d10 + 1.0D;
			double d12 = (Math.sin(i * 3.141593F / size) + 1.0F) * d10 + 1.0D;

			int j = (int) Math.floor(d7 - d11 / 2.0D);
			int k = (int) Math.floor(d8 - d12 / 2.0D);
			int m = (int) Math.floor(d9 - d11 / 2.0D);

			int n = (int) Math.floor(d7 + d11 / 2.0D);
			int i1 = (int) Math.floor(d8 + d12 / 2.0D);
			int i2 = (int) Math.floor(d9 + d11 / 2.0D);

			for (int i3 = j; i3 <= n; i3++){
				double d13 = (i3 + 0.5D - d7) / (d11 / 2.0D);

				if (d13 * d13 < 1.0D){
					for (int i4 = k; i4 <= i1; i4++){
						double d14 = (i4 + 0.5D - d8) / (d12 / 2.0D);

						if (d13 * d13 + d14 * d14 < 1.0D){
							for (int i5 = m; i5 <= i2; i5++){
								double d15 = (i5 + 0.5D - d9) / (d11 / 2.0D);

								if ((d13 * d13 + d14 * d14 + d15 * d15 >= 1.0D) || (!region.isInRegion(i3, i4, i5) || region.getType(i3, i4, i5) != Material.STONE)){
									continue;
								}

								region.setType(i3, i4, i5, oreType);
							}
						}
					}
				}
			}
		}
	}

	@Override
	public void populate(WorldInfo world, Random random, int chunkX, int chunkZ, LimitedRegion region) {
		int x, y, z, i;

		int worldChunkX = chunkX * 16;
		int worldChunkZ = chunkZ * 16;
		
		for (i = 0; i < 10; ++i){
			x = worldChunkX + this.random.nextInt(16);
			z = worldChunkZ + this.random.nextInt(16);
			y = this.random.nextInt(128);

			this.createPocket(region, Material.NETHER_QUARTZ_ORE, 8, x, y, z);
		}
		
		for (i = 0; i < 5; ++i){
			x = worldChunkX + this.random.nextInt(16);
			z = worldChunkZ + this.random.nextInt(16);
			y = this.random.nextInt(128);

			this.createPocket(region, Material.EMERALD_ORE, 4, x, y, z);
		}
		
		for (i = 0; i < 5; ++i){
			x = worldChunkX + this.random.nextInt(16);
			z = worldChunkZ + this.random.nextInt(16);
			y = this.random.nextInt(128);

			this.createPocket(region, Material.GOLD_ORE, 6, x, y, z);
		}
		
		for (i = 0; i < 5; ++i){
			x = worldChunkX + this.random.nextInt(16);
			z = worldChunkZ + this.random.nextInt(16);
			y = this.random.nextInt(128);

			this.createPocket(region, Material.IRON_ORE, 8, x, y, z);
		}
	}

}
