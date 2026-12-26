package net.minecraft.src;

public class BiomeGenDesert extends BiomeGenBase {
	public BiomeGenDesert(int var1) {
		super(var1);
		this.spawnableCreatureList.clear();
		this.topBlock = (byte)Block.sand.blockID;
		this.fillerBlock = (byte)Block.sand.blockID;
		this.decorator.treesPerChunk = -999;
		this.decorator.deadBushPerChunk = 2;
		this.decorator.reedsPerChunk = 50;
		this.decorator.field_35289_x = 10;
	}
}
