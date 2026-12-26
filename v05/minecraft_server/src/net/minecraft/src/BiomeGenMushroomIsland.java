package net.minecraft.src;

public class BiomeGenMushroomIsland extends BiomeGenBase {
	public BiomeGenMushroomIsland(int var1) {
		super(var1);
		this.decorator.treesPerChunk = -100;
		this.decorator.flowersPerChunk = -100;
		this.decorator.grassPerChunk = -100;
		this.decorator.mushroomsPerChunk = 1;
		this.decorator.field_40318_J = 1;
		this.topBlock = (byte)Block.mycelium.blockID;
		this.spawnableMonsterList.clear();
		this.spawnableCreatureList.clear();
		this.spawnableWaterCreatureList.clear();
		this.spawnableCreatureList.add(new SpawnListEntry(EntityMooshroom.class, 8, 4, 8));
	}
}
