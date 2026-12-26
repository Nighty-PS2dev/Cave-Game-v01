package net.minecraft.src;

public class BiomeGenPlains extends BiomeGenBase {
	protected BiomeGenPlains(int var1) {
		super(var1);
		this.decorator.treesPerChunk = -999;
		this.decorator.flowersPerChunk = 4;
		this.decorator.grassPerChunk = 10;
	}
}
