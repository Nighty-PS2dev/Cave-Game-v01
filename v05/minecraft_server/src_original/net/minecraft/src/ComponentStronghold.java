package net.minecraft.src;

import java.util.List;
import java.util.Random;

abstract class ComponentStronghold extends StructureComponent {
	protected ComponentStronghold(int var1) {
		super(var1);
	}

	protected void placeDoor(World var1, Random var2, StructureBoundingBox var3, EnumDoor var4, int var5, int var6, int var7) {
		switch(EnumDoorHelper.doorEnum[var4.ordinal()]) {
		case 1:
		default:
			this.fillWithBlocks(var1, var3, var5, var6, var7, var5 + 3 - 1, var6 + 3 - 1, var7, 0, 0, false);
			break;
		case 2:
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5, var6, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5, var6 + 1, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5 + 1, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5 + 2, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5 + 2, var6 + 1, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5 + 2, var6, var7, var3);
			this.func_35309_a(var1, Block.doorWood.blockID, 0, var5 + 1, var6, var7, var3);
			this.func_35309_a(var1, Block.doorWood.blockID, 8, var5 + 1, var6 + 1, var7, var3);
			break;
		case 3:
			this.func_35309_a(var1, 0, 0, var5 + 1, var6, var7, var3);
			this.func_35309_a(var1, 0, 0, var5 + 1, var6 + 1, var7, var3);
			this.func_35309_a(var1, Block.fenceIron.blockID, 0, var5, var6, var7, var3);
			this.func_35309_a(var1, Block.fenceIron.blockID, 0, var5, var6 + 1, var7, var3);
			this.func_35309_a(var1, Block.fenceIron.blockID, 0, var5, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.fenceIron.blockID, 0, var5 + 1, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.fenceIron.blockID, 0, var5 + 2, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.fenceIron.blockID, 0, var5 + 2, var6 + 1, var7, var3);
			this.func_35309_a(var1, Block.fenceIron.blockID, 0, var5 + 2, var6, var7, var3);
			break;
		case 4:
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5, var6, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5, var6 + 1, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5 + 1, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5 + 2, var6 + 2, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5 + 2, var6 + 1, var7, var3);
			this.func_35309_a(var1, Block.stoneBrick.blockID, 0, var5 + 2, var6, var7, var3);
			this.func_35309_a(var1, Block.doorSteel.blockID, 0, var5 + 1, var6, var7, var3);
			this.func_35309_a(var1, Block.doorSteel.blockID, 8, var5 + 1, var6 + 1, var7, var3);
			this.func_35309_a(var1, Block.button.blockID, this.func_35301_c(Block.button.blockID, 4), var5 + 2, var6 + 1, var7 + 1, var3);
			this.func_35309_a(var1, Block.button.blockID, this.func_35301_c(Block.button.blockID, 3), var5 + 2, var6 + 1, var7 - 1, var3);
		}

	}

	protected EnumDoor func_35322_a(Random var1) {
		int var2 = var1.nextInt(5);
		switch(var2) {
		case 0:
		case 1:
		default:
			return EnumDoor.OPENING;
		case 2:
			return EnumDoor.WOOD_DOOR;
		case 3:
			return EnumDoor.GRATES;
		case 4:
			return EnumDoor.IRON_DOOR;
		}
	}

	protected StructureComponent func_35324_a(ComponentStrongholdStairs2 var1, List var2, Random var3, int var4, int var5) {
		switch(this.coordBaseMode) {
		case 0:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 + var4, this.boundingBox.y1 + var5, this.boundingBox.z2 + 1, this.coordBaseMode, this.func_35305_c());
		case 1:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var5, this.boundingBox.z1 + var4, this.coordBaseMode, this.func_35305_c());
		case 2:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 + var4, this.boundingBox.y1 + var5, this.boundingBox.z1 - 1, this.coordBaseMode, this.func_35305_c());
		case 3:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var5, this.boundingBox.z1 + var4, this.coordBaseMode, this.func_35305_c());
		default:
			return null;
		}
	}

	protected StructureComponent func_35321_b(ComponentStrongholdStairs2 var1, List var2, Random var3, int var4, int var5) {
		switch(this.coordBaseMode) {
		case 0:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 1, this.func_35305_c());
		case 1:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z1 - 1, 2, this.func_35305_c());
		case 2:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 1, this.func_35305_c());
		case 3:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z1 - 1, 2, this.func_35305_c());
		default:
			return null;
		}
	}

	protected StructureComponent func_35320_c(ComponentStrongholdStairs2 var1, List var2, Random var3, int var4, int var5) {
		switch(this.coordBaseMode) {
		case 0:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 3, this.func_35305_c());
		case 1:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z2 + 1, 0, this.func_35305_c());
		case 2:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var4, this.boundingBox.z1 + var5, 3, this.func_35305_c());
		case 3:
			return StructureStrongholdPieces.func_35624_a(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var4, this.boundingBox.z2 + 1, 0, this.func_35305_c());
		default:
			return null;
		}
	}

	protected static boolean func_35319_a(StructureBoundingBox var0) {
		return var0 != null && var0.y1 > 10;
	}
}
