package net.minecraft.src;

import java.util.List;
import java.util.Random;

public class ComponentMineshaftCross extends StructureComponent {
	private final int field_35364_a;
	private final boolean field_35363_b;

	public ComponentMineshaftCross(int var1, Random var2, StructureBoundingBox var3, int var4) {
		super(var1);
		this.field_35364_a = var4;
		this.boundingBox = var3;
		this.field_35363_b = var3.bbHeight() > 3;
	}

	public static StructureBoundingBox func_35362_a(List var0, Random var1, int var2, int var3, int var4, int var5) {
		StructureBoundingBox var6 = new StructureBoundingBox(var2, var3, var4, var2, var3 + 2, var4);
		if(var1.nextInt(4) == 0) {
			var6.y2 += 4;
		}

		switch(var5) {
		case 0:
			var6.x1 = var2 - 1;
			var6.x2 = var2 + 3;
			var6.z2 = var4 + 4;
			break;
		case 1:
			var6.x1 = var2 - 4;
			var6.z1 = var4 - 1;
			var6.z2 = var4 + 3;
			break;
		case 2:
			var6.x1 = var2 - 1;
			var6.x2 = var2 + 3;
			var6.z1 = var4 - 4;
			break;
		case 3:
			var6.x2 = var2 + 4;
			var6.z1 = var4 - 1;
			var6.z2 = var4 + 3;
		}

		return StructureComponent.canFitInside(var0, var6) != null ? null : var6;
	}

	public void buildComponent(StructureComponent var1, List var2, Random var3) {
		int var4 = this.func_35305_c();
		switch(this.field_35364_a) {
		case 0:
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z2 + 1, 0, var4);
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1, this.boundingBox.z1 + 1, 1, var4);
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1, this.boundingBox.z1 + 1, 3, var4);
			break;
		case 1:
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z1 - 1, 2, var4);
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z2 + 1, 0, var4);
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1, this.boundingBox.z1 + 1, 1, var4);
			break;
		case 2:
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z1 - 1, 2, var4);
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1, this.boundingBox.z1 + 1, 1, var4);
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1, this.boundingBox.z1 + 1, 3, var4);
			break;
		case 3:
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z1 - 1, 2, var4);
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z2 + 1, 0, var4);
			StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1, this.boundingBox.z1 + 1, 3, var4);
		}

		if(this.field_35363_b) {
			if(var3.nextBoolean()) {
				StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + 1, this.boundingBox.y1 + 3 + 1, this.boundingBox.z1 - 1, 2, var4);
			}

			if(var3.nextBoolean()) {
				StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + 3 + 1, this.boundingBox.z1 + 1, 1, var4);
			}

			if(var3.nextBoolean()) {
				StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + 3 + 1, this.boundingBox.z1 + 1, 3, var4);
			}

			if(var3.nextBoolean()) {
				StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + 1, this.boundingBox.y1 + 3 + 1, this.boundingBox.z2 + 1, 0, var4);
			}
		}

	}

	public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
		if(this.isLiquidInStructureBoundingBox(var1, var3)) {
			return false;
		} else {
			if(this.field_35363_b) {
				this.fillWithBlocks(var1, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z1, this.boundingBox.x2 - 1, this.boundingBox.y1 + 3 - 1, this.boundingBox.z2, 0, 0, false);
				this.fillWithBlocks(var1, var3, this.boundingBox.x1, this.boundingBox.y1, this.boundingBox.z1 + 1, this.boundingBox.x2, this.boundingBox.y1 + 3 - 1, this.boundingBox.z2 - 1, 0, 0, false);
				this.fillWithBlocks(var1, var3, this.boundingBox.x1 + 1, this.boundingBox.y2 - 2, this.boundingBox.z1, this.boundingBox.x2 - 1, this.boundingBox.y2, this.boundingBox.z2, 0, 0, false);
				this.fillWithBlocks(var1, var3, this.boundingBox.x1, this.boundingBox.y2 - 2, this.boundingBox.z1 + 1, this.boundingBox.x2, this.boundingBox.y2, this.boundingBox.z2 - 1, 0, 0, false);
				this.fillWithBlocks(var1, var3, this.boundingBox.x1 + 1, this.boundingBox.y1 + 3, this.boundingBox.z1 + 1, this.boundingBox.x2 - 1, this.boundingBox.y1 + 3, this.boundingBox.z2 - 1, 0, 0, false);
			} else {
				this.fillWithBlocks(var1, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z1, this.boundingBox.x2 - 1, this.boundingBox.y2, this.boundingBox.z2, 0, 0, false);
				this.fillWithBlocks(var1, var3, this.boundingBox.x1, this.boundingBox.y1, this.boundingBox.z1 + 1, this.boundingBox.x2, this.boundingBox.y2, this.boundingBox.z2 - 1, 0, 0, false);
			}

			this.fillWithBlocks(var1, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z1 + 1, this.boundingBox.x1 + 1, this.boundingBox.y2, this.boundingBox.z1 + 1, Block.planks.blockID, 0, false);
			this.fillWithBlocks(var1, var3, this.boundingBox.x1 + 1, this.boundingBox.y1, this.boundingBox.z2 - 1, this.boundingBox.x1 + 1, this.boundingBox.y2, this.boundingBox.z2 - 1, Block.planks.blockID, 0, false);
			this.fillWithBlocks(var1, var3, this.boundingBox.x2 - 1, this.boundingBox.y1, this.boundingBox.z1 + 1, this.boundingBox.x2 - 1, this.boundingBox.y2, this.boundingBox.z1 + 1, Block.planks.blockID, 0, false);
			this.fillWithBlocks(var1, var3, this.boundingBox.x2 - 1, this.boundingBox.y1, this.boundingBox.z2 - 1, this.boundingBox.x2 - 1, this.boundingBox.y2, this.boundingBox.z2 - 1, Block.planks.blockID, 0, false);
			return true;
		}
	}
}
