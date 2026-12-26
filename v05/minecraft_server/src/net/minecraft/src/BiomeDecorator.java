package net.minecraft.src;

import java.util.Random;

public class BiomeDecorator {
	protected World curWorldObj;
	protected Random randomGenerator;
	protected int chunk_X;
	protected int chunk_Z;
	protected BiomeGenBase biomeGenerator;
	protected WorldGenerator clayGenerator = new WorldGenClay(4);
	protected WorldGenerator sandGenerator = new WorldGenSand(7, Block.sand.blockID);
	protected WorldGenerator gravelGenerator = new WorldGenSand(6, Block.gravel.blockID);
	protected WorldGenerator dirtGenerator = new WorldGenMinable(Block.dirt.blockID, 32);
	protected WorldGenerator gravelGen = new WorldGenMinable(Block.gravel.blockID, 32);
	protected WorldGenerator coalGen = new WorldGenMinable(Block.oreCoal.blockID, 16);
	protected WorldGenerator ironGen = new WorldGenMinable(Block.oreIron.blockID, 8);
	protected WorldGenerator goldGen = new WorldGenMinable(Block.oreGold.blockID, 8);
	protected WorldGenerator redstoneGen = new WorldGenMinable(Block.oreRedstone.blockID, 7);
	protected WorldGenerator diamondGen = new WorldGenMinable(Block.oreDiamond.blockID, 7);
	protected WorldGenerator lapisGen = new WorldGenMinable(Block.oreLapis.blockID, 6);
	protected WorldGenerator plantYellowGen = new WorldGenFlowers(Block.plantYellow.blockID);
	protected WorldGenerator plantRedGen = new WorldGenFlowers(Block.plantRed.blockID);
	protected WorldGenerator mushroomBrownGen = new WorldGenFlowers(Block.mushroomBrown.blockID);
	protected WorldGenerator mushroomRedGen = new WorldGenFlowers(Block.mushroomRed.blockID);
	protected WorldGenerator field_40320_u = new WorldGenBigMushroom();
	protected WorldGenerator field_35286_p = new WorldGenReed();
	protected WorldGenerator field_35285_q = new WorldGenCactus();
	protected WorldGenerator field_40322_x = new MapGenWaterlily();
	protected int field_40321_y = 0;
	protected int treesPerChunk = 0;
	protected int flowersPerChunk = 2;
	protected int grassPerChunk = 1;
	protected int deadBushPerChunk = 0;
	protected int mushroomsPerChunk = 0;
	protected int reedsPerChunk = 0;
	protected int field_35289_x = 0;
	protected int field_35288_y = 1;
	protected int field_35287_z = 3;
	protected int clayPerChunk = 1;
	protected int field_40318_J = 0;
	public boolean field_40319_K = true;

	public BiomeDecorator(BiomeGenBase var1) {
		this.biomeGenerator = var1;
	}

	public void Decorates(World var1, Random var2, int var3, int var4) {
		if(this.curWorldObj != null) {
			throw new RuntimeException("Already decorating!!");
		} else {
			this.curWorldObj = var1;
			this.randomGenerator = var2;
			this.chunk_X = var3;
			this.chunk_Z = var4;
			this.func_35256_b();
			this.curWorldObj = null;
			this.randomGenerator = null;
		}
	}

	protected void func_35256_b() {
		this.generateOres();

		int var1;
		int var2;
		int var3;
		for(var1 = 0; var1 < this.field_35287_z; ++var1) {
			var2 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var3 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.sandGenerator.generate(this.curWorldObj, this.randomGenerator, var2, this.curWorldObj.findTopSolidBlock(var2, var3), var3);
		}

		for(var1 = 0; var1 < this.clayPerChunk; ++var1) {
			var2 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var3 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.clayGenerator.generate(this.curWorldObj, this.randomGenerator, var2, this.curWorldObj.findTopSolidBlock(var2, var3), var3);
		}

		for(var1 = 0; var1 < this.field_35288_y; ++var1) {
			var2 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var3 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.sandGenerator.generate(this.curWorldObj, this.randomGenerator, var2, this.curWorldObj.findTopSolidBlock(var2, var3), var3);
		}

		var1 = this.treesPerChunk;
		if(this.randomGenerator.nextInt(10) == 0) {
			++var1;
		}

		int var4;
		for(var2 = 0; var2 < var1; ++var2) {
			var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			WorldGenerator var5 = this.biomeGenerator.getRandomWorldGenForTrees(this.randomGenerator);
			var5.func_420_a(1.0D, 1.0D, 1.0D);
			var5.generate(this.curWorldObj, this.randomGenerator, var3, this.curWorldObj.getHeightValue(var3, var4), var4);
		}

		for(var2 = 0; var2 < this.field_40318_J; ++var2) {
			var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.field_40320_u.generate(this.curWorldObj, this.randomGenerator, var3, this.curWorldObj.getHeightValue(var3, var4), var4);
		}

		int var7;
		for(var2 = 0; var2 < this.flowersPerChunk; ++var2) {
			var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var4 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.plantYellowGen.generate(this.curWorldObj, this.randomGenerator, var3, var4, var7);
			if(this.randomGenerator.nextInt(4) == 0) {
				var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
				var4 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
				var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
				this.plantRedGen.generate(this.curWorldObj, this.randomGenerator, var3, var4, var7);
			}
		}

		for(var2 = 0; var2 < this.grassPerChunk; ++var2) {
			byte var8 = 1;
			var4 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var7 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			int var6 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			(new WorldGenTallGrass(Block.tallGrass.blockID, var8)).generate(this.curWorldObj, this.randomGenerator, var4, var7, var6);
		}

		for(var2 = 0; var2 < this.deadBushPerChunk; ++var2) {
			var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var4 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			(new WorldGenDeadBush(Block.deadBush.blockID)).generate(this.curWorldObj, this.randomGenerator, var3, var4, var7);
		}

		for(var2 = 0; var2 < this.field_40321_y; ++var2) {
			var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;

			for(var7 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax); var7 > 0 && this.curWorldObj.getBlockId(var3, var7 - 1, var4) == 0; --var7) {
			}

			this.field_40322_x.generate(this.curWorldObj, this.randomGenerator, var3, var7, var4);
		}

		for(var2 = 0; var2 < this.mushroomsPerChunk; ++var2) {
			if(this.randomGenerator.nextInt(4) == 0) {
				var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
				var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
				var7 = this.curWorldObj.getHeightValue(var3, var4);
				this.mushroomBrownGen.generate(this.curWorldObj, this.randomGenerator, var3, var7, var4);
			}

			if(this.randomGenerator.nextInt(8) == 0) {
				var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
				var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
				var7 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
				this.mushroomRedGen.generate(this.curWorldObj, this.randomGenerator, var3, var7, var4);
			}
		}

		if(this.randomGenerator.nextInt(4) == 0) {
			var2 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var3 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.mushroomBrownGen.generate(this.curWorldObj, this.randomGenerator, var2, var3, var4);
		}

		if(this.randomGenerator.nextInt(8) == 0) {
			var2 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var3 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.mushroomRedGen.generate(this.curWorldObj, this.randomGenerator, var2, var3, var4);
		}

		for(var2 = 0; var2 < this.reedsPerChunk; ++var2) {
			var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			var7 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			this.field_35286_p.generate(this.curWorldObj, this.randomGenerator, var3, var7, var4);
		}

		for(var2 = 0; var2 < 10; ++var2) {
			var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var4 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.field_35286_p.generate(this.curWorldObj, this.randomGenerator, var3, var4, var7);
		}

		if(this.randomGenerator.nextInt(32) == 0) {
			var2 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var3 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			var4 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			(new WorldGenPumpkin()).generate(this.curWorldObj, this.randomGenerator, var2, var3, var4);
		}

		for(var2 = 0; var2 < this.field_35289_x; ++var2) {
			var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
			var4 = this.randomGenerator.nextInt(this.curWorldObj.worldYMax);
			var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
			this.field_35285_q.generate(this.curWorldObj, this.randomGenerator, var3, var4, var7);
		}

		if(this.field_40319_K) {
			for(var2 = 0; var2 < 50; ++var2) {
				var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
				var4 = this.randomGenerator.nextInt(this.randomGenerator.nextInt(this.curWorldObj.worldYMax - 8) + 8);
				var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
				(new WorldGenLiquids(Block.waterMoving.blockID)).generate(this.curWorldObj, this.randomGenerator, var3, var4, var7);
			}

			for(var2 = 0; var2 < 20; ++var2) {
				var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
				var4 = this.randomGenerator.nextInt(this.randomGenerator.nextInt(this.randomGenerator.nextInt(this.curWorldObj.worldYMax - 16) + 8) + 8);
				var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
				(new WorldGenLiquids(Block.lavaMoving.blockID)).generate(this.curWorldObj, this.randomGenerator, var3, var4, var7);
			}
		}

	}

	protected void func_35257_a(int var1, WorldGenerator var2, int var3, int var4) {
		for(int var5 = 0; var5 < var1; ++var5) {
			int var6 = this.chunk_X + this.randomGenerator.nextInt(16);
			int var7 = this.randomGenerator.nextInt(var4 - var3) + var3;
			int var8 = this.chunk_Z + this.randomGenerator.nextInt(16);
			var2.generate(this.curWorldObj, this.randomGenerator, var6, var7, var8);
		}

	}

	protected void func_35254_b(int var1, WorldGenerator var2, int var3, int var4) {
		for(int var5 = 0; var5 < var1; ++var5) {
			int var6 = this.chunk_X + this.randomGenerator.nextInt(16);
			int var7 = this.randomGenerator.nextInt(var4) + this.randomGenerator.nextInt(var4) + (var3 - var4);
			int var8 = this.chunk_Z + this.randomGenerator.nextInt(16);
			var2.generate(this.curWorldObj, this.randomGenerator, var6, var7, var8);
		}

	}

	protected void generateOres() {
		this.func_35257_a(20, this.dirtGenerator, 0, this.curWorldObj.worldYMax);
		this.func_35257_a(10, this.gravelGen, 0, this.curWorldObj.worldYMax);
		this.func_35257_a(20, this.coalGen, 0, this.curWorldObj.worldYMax);
		this.func_35257_a(20, this.ironGen, 0, this.curWorldObj.worldYMax / 2);
		this.func_35257_a(2, this.goldGen, 0, this.curWorldObj.worldYMax / 4);
		this.func_35257_a(8, this.redstoneGen, 0, this.curWorldObj.worldYMax / 8);
		this.func_35257_a(1, this.diamondGen, 0, this.curWorldObj.worldYMax / 8);
		this.func_35254_b(1, this.lapisGen, this.curWorldObj.worldYMax / 8, this.curWorldObj.worldYMax / 8);
	}
}
