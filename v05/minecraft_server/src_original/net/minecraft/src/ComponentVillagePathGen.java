package net.minecraft.src;

import java.util.List;
import java.util.Random;

public class ComponentVillagePathGen extends ComponentVillageRoadPiece {
	private int field_35379_a;

	public ComponentVillagePathGen(int var1, Random var2, StructureBoundingBox var3, int var4) {
		super(var1);
		this.coordBaseMode = var4;
		this.boundingBox = var3;
		this.field_35379_a = Math.max(var3.bbWidth(), var3.bbDepth());
	}

	public void buildComponent(StructureComponent var1, List var2, Random var3) {
		boolean var4 = false;

		int var5;
		StructureComponent var6;
		for(var5 = var3.nextInt(5); var5 < this.field_35379_a - 8; var5 += 2 + var3.nextInt(5)) {
			var6 = this.func_35368_a((ComponentVillageStartPiece)var1, var2, var3, 0, var5);
			if(var6 != null) {
				var5 += Math.max(var6.boundingBox.bbWidth(), var6.boundingBox.bbDepth());
				var4 = true;
			}
		}

		for(var5 = var3.nextInt(5); var5 < this.field_35379_a - 8; var5 += 2 + var3.nextInt(5)) {
			var6 = this.func_35369_b((ComponentVillageStartPiece)var1, var2, var3, 0, var5);
			if(var6 != null) {
				var5 += Math.max(var6.boundingBox.bbWidth(), var6.boundingBox.bbDepth());
				var4 = true;
			}
		}

		if(var4 && var3.nextInt(3) > 0) {
			switch(this.coordBaseMode) {
			case 0:
				StructureVillagePieces.getNextStructureComponentVillagePath((ComponentVillageStartPiece)var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1, this.boundingBox.z2 - 2, 1, this.func_35305_c());
				break;
			case 1:
				StructureVillagePieces.getNextStructureComponentVillagePath((ComponentVillageStartPiece)var1, var2, var3, this.boundingBox.x1, this.boundingBox.y1, this.boundingBox.z1 - 1, 2, this.func_35305_c());
				break;
			case 2:
				StructureVillagePieces.getNextStructureComponentVillagePath((ComponentVillageStartPiece)var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1, this.boundingBox.z1, 1, this.func_35305_c());
				break;
			case 3:
				StructureVillagePieces.getNextStructureComponentVillagePath((ComponentVillageStartPiece)var1, var2, var3, this.boundingBox.x2 - 2, this.boundingBox.y1, this.boundingBox.z1 - 1, 2, this.func_35305_c());
			}
		}

		if(var4 && var3.nextInt(3) > 0) {
			switch(this.coordBaseMode) {
			case 0:
				StructureVillagePieces.getNextStructureComponentVillagePath((ComponentVillageStartPiece)var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1, this.boundingBox.z2 - 2, 3, this.func_35305_c());
				break;
			case 1:
				StructureVillagePieces.getNextStructureComponentVillagePath((ComponentVillageStartPiece)var1, var2, var3, this.boundingBox.x1, this.boundingBox.y1, this.boundingBox.z2 + 1, 0, this.func_35305_c());
				break;
			case 2:
				StructureVillagePieces.getNextStructureComponentVillagePath((ComponentVillageStartPiece)var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1, this.boundingBox.z1, 3, this.func_35305_c());
				break;
			case 3:
				StructureVillagePieces.getNextStructureComponentVillagePath((ComponentVillageStartPiece)var1, var2, var3, this.boundingBox.x2 - 2, this.boundingBox.y1, this.boundingBox.z2 + 1, 0, this.func_35305_c());
			}
		}

	}

	public static StructureBoundingBox func_35378_a(ComponentVillageStartPiece var0, List var1, Random var2, int var3, int var4, int var5, int var6) {
		for(int var7 = 7 * MathHelper.func_35476_a(var2, 3, 5); var7 >= 7; var7 -= 7) {
			StructureBoundingBox var8 = StructureBoundingBox.func_35663_a(var3, var4, var5, 0, 0, 0, 3, 3, var7, var6);
			if(StructureComponent.canFitInside(var1, var8) == null) {
				return var8;
			}
		}

		return null;
	}

	public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
		for(int var4 = this.boundingBox.x1; var4 <= this.boundingBox.x2; ++var4) {
			for(int var5 = this.boundingBox.z1; var5 <= this.boundingBox.z2; ++var5) {
				if(var3.isInBbVolume(var4, 64, var5)) {
					int var6 = var1.findTopSolidBlock(var4, var5) - 1;
					var1.setBlock(var4, var6, var5, Block.gravel.blockID);
				}
			}
		}

		return true;
	}
}
