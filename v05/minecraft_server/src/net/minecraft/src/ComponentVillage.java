package net.minecraft.src;

import java.util.List;
import java.util.Random;

abstract class ComponentVillage extends StructureComponent {
	private int field_39005_a;

	protected ComponentVillage(int var1) {
		super(var1);
	}

	protected StructureComponent func_35368_a(ComponentVillageStartPiece var1, List var2, Random var3, int var4, int var5) {
		switch(this.coordBaseMode) {
		case 0:
			return StructureVillagePieces.getNextStructureComponent(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 1, this.func_35305_c());
		case 1:
			return StructureVillagePieces.getNextStructureComponent(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z1 - 1, 2, this.func_35305_c());
		case 2:
			return StructureVillagePieces.getNextStructureComponent(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 1, this.func_35305_c());
		case 3:
			return StructureVillagePieces.getNextStructureComponent(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z1 - 1, 2, this.func_35305_c());
		default:
			return null;
		}
	}

	protected StructureComponent func_35369_b(ComponentVillageStartPiece var1, List var2, Random var3, int var4, int var5) {
		switch(this.coordBaseMode) {
		case 0:
			return StructureVillagePieces.getNextStructureComponent(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 3, this.func_35305_c());
		case 1:
			return StructureVillagePieces.getNextStructureComponent(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z2 + 1, 0, this.func_35305_c());
		case 2:
			return StructureVillagePieces.getNextStructureComponent(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 3, this.func_35305_c());
		case 3:
			return StructureVillagePieces.getNextStructureComponent(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z2 + 1, 0, this.func_35305_c());
		default:
			return null;
		}
	}

	protected int getFoundationLevel(World var1, StructureBoundingBox var2) {
		int var3 = 0;
		int var4 = 0;

		for(int var5 = this.boundingBox.z1; var5 <= this.boundingBox.z2; ++var5) {
			for(int var6 = this.boundingBox.x1; var6 <= this.boundingBox.x2; ++var6) {
				if(var2.isInBbVolume(var6, 64, var5)) {
					var3 += Math.max(var1.findTopSolidBlock(var6, var5), var1.worldOceanHeight);
					++var4;
				}
			}
		}

		if(var4 == 0) {
			return -1;
		} else {
			return var3 / var4;
		}
	}

	protected static boolean func_35366_a(StructureBoundingBox var0) {
		return var0 != null && var0.y1 > 10;
	}

	protected void func_40309_a(World var1, StructureBoundingBox var2, int var3, int var4, int var5, int var6) {
		if(this.field_39005_a < var6) {
			for(int var7 = this.field_39005_a; var7 < var6; ++var7) {
				int var8 = this.func_35306_a(var3 + var7, var5);
				int var9 = this.func_35300_a(var4);
				int var10 = this.func_35296_b(var3 + var7, var5);
				if(!var2.isInBbVolume(var8, var9, var10)) {
					break;
				}

				++this.field_39005_a;
				EntityVillager var11 = new EntityVillager(var1, this.func_40310_a(var7));
				var11.setLocationAndAngles((double)var8 + 0.5D, (double)var9, (double)var10 + 0.5D, 0.0F, 0.0F);
				var1.entityJoinedWorld(var11);
			}

		}
	}

	protected int func_40310_a(int var1) {
		return 0;
	}
}
