package net.minecraft.src;

import java.util.Random;

public class BiomeGenSwamp extends BiomeGenBase {
	protected BiomeGenSwamp(int var1) {
		super(var1);
		this.decorator.treesPerChunk = 2;
		this.decorator.flowersPerChunk = -999;
		this.decorator.deadBushPerChunk = 1;
		this.decorator.mushroomsPerChunk = 8;
		this.decorator.reedsPerChunk = 10;
		this.decorator.clayPerChunk = 1;
		this.decorator.field_40321_y = 4;
		this.field_40461_A = 14745456;
	}

	public WorldGenerator getRandomWorldGenForTrees(Random var1) {
		return this.swampTreeGenerator;
	}
}
