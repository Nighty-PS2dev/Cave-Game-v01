package net.minecraft.src;

import java.util.Iterator;
import java.util.List;
import java.util.Random;

abstract class ComponentNetherBridgePiece extends StructureComponent {
	protected ComponentNetherBridgePiece(int var1) {
		super(var1);
	}

	private int func_40282_a(List var1) {
		boolean var2 = false;
		int var3 = 0;

		StructureNetherBridgePieceWeight var5;
		for(Iterator var4 = var1.iterator(); var4.hasNext(); var3 += var5.field_40653_b) {
			var5 = (StructureNetherBridgePieceWeight)var4.next();
			if(var5.field_40651_d > 0 && var5.field_40654_c < var5.field_40651_d) {
				var2 = true;
			}
		}

		return var2 ? var3 : -1;
	}

	private ComponentNetherBridgePiece func_40284_a(ComponentNetherBridgeStartPiece var1, List var2, List var3, Random var4, int var5, int var6, int var7, int var8, int var9) {
		int var10 = this.func_40282_a(var2);
		boolean var11 = var10 > 0 && var9 <= 30;
		int var12 = 0;

		while(var12 < 5 && var11) {
			++var12;
			int var13 = var4.nextInt(var10);
			Iterator var14 = var2.iterator();

			while(var14.hasNext()) {
				StructureNetherBridgePieceWeight var15 = (StructureNetherBridgePieceWeight)var14.next();
				var13 -= var15.field_40653_b;
				if(var13 < 0) {
					if(!var15.func_40649_a(var9) || var15 == var1.field_40296_a && !var15.field_40652_e) {
						break;
					}

					ComponentNetherBridgePiece var16 = StructureNetherBridgePieces.func_40538_a(var15, var3, var4, var5, var6, var7, var8, var9);
					if(var16 != null) {
						++var15.field_40654_c;
						var1.field_40296_a = var15;
						if(!var15.func_40650_a()) {
							var2.remove(var15);
						}

						return var16;
					}
				}
			}
		}

		StructureNetherBridgeEnd var17 = StructureNetherBridgeEnd.func_40301_a(var3, var4, var5, var6, var7, var8, var9);
		return var17;
	}

	private StructureComponent func_40283_a(ComponentNetherBridgeStartPiece var1, List var2, Random var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
		if(Math.abs(var4 - var1.getStructureBoundingBox().x1) <= 112 && Math.abs(var6 - var1.getStructureBoundingBox().z1) <= 112) {
			List var12 = var1.field_40294_b;
			if(var9) {
				var12 = var1.field_40295_c;
			}

			ComponentNetherBridgePiece var11 = this.func_40284_a(var1, var12, var2, var3, var4, var5, var6, var7, var8 + 1);
			if(var11 != null) {
				var2.add(var11);
				var1.field_40293_d.add(var11);
			}

			return var11;
		} else {
			StructureNetherBridgeEnd var10 = StructureNetherBridgeEnd.func_40301_a(var2, var3, var4, var5, var6, var7, var8);
			return var10;
		}
	}

	protected StructureComponent func_40287_a(ComponentNetherBridgeStartPiece var1, List var2, Random var3, int var4, int var5, boolean var6) {
		switch(this.coordBaseMode) {
		case 0:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 + var4, this.boundingBox.y1 + var5, this.boundingBox.z2 + 1, this.coordBaseMode, this.func_35305_c(), var6);
		case 1:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var5, this.boundingBox.z1 + var4, this.coordBaseMode, this.func_35305_c(), var6);
		case 2:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 + var4, this.boundingBox.y1 + var5, this.boundingBox.z1 - 1, this.coordBaseMode, this.func_35305_c(), var6);
		case 3:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var5, this.boundingBox.z1 + var4, this.coordBaseMode, this.func_35305_c(), var6);
		default:
			return null;
		}
	}

	protected StructureComponent func_40285_b(ComponentNetherBridgeStartPiece var1, List var2, Random var3, int var4, int var5, boolean var6) {
		switch(this.coordBaseMode) {
		case 0:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 1, this.func_35305_c(), var6);
		case 1:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z1 - 1, 2, this.func_35305_c(), var6);
		case 2:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 1, this.func_35305_c(), var6);
		case 3:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z1 - 1, 2, this.func_35305_c(), var6);
		default:
			return null;
		}
	}

	protected StructureComponent func_40288_c(ComponentNetherBridgeStartPiece var1, List var2, Random var3, int var4, int var5, boolean var6) {
		switch(this.coordBaseMode) {
		case 0:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 3, this.func_35305_c(), var6);
		case 1:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z2 + 1, 0, this.func_35305_c(), var6);
		case 2:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 3, this.func_35305_c(), var6);
		case 3:
			return this.func_40283_a(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z2 + 1, 0, this.func_35305_c(), var6);
		default:
			return null;
		}
	}

	protected static boolean func_40286_a(StructureBoundingBox var0) {
		return var0 != null && var0.y1 > 10;
	}
}
