package net.minecraft.src;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class ComponentMineshaftRoom extends StructureComponent {
	private LinkedList field_35356_a = new LinkedList();

	public ComponentMineshaftRoom(int var1, Random var2, int var3, int var4) {
		super(var1);
		this.boundingBox = new StructureBoundingBox(var3, 50, var4, var3 + 7 + var2.nextInt(6), 54 + var2.nextInt(6), var4 + 7 + var2.nextInt(6));
	}

	public void buildComponent(StructureComponent var1, List var2, Random var3) {
		int var4 = this.func_35305_c();
		int var6 = this.boundingBox.bbHeight() - 3 - 1;
		if(var6 <= 0) {
			var6 = 1;
		}

		int var5;
		StructureComponent var7;
		StructureBoundingBox var8;
		for(var5 = 0; var5 < this.boundingBox.bbWidth(); var5 += 4) {
			var5 += var3.nextInt(this.boundingBox.bbWidth());
			if(var5 + 3 > this.boundingBox.bbWidth()) {
				break;
			}

			var7 = StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var3.nextInt(var6) + 1, this.boundingBox.z1 - 1, 2, var4);
			if(var7 != null) {
				var8 = var7.getStructureBoundingBox();
				this.field_35356_a.add(new StructureBoundingBox(var8.x1, var8.y1, this.boundingBox.z1, var8.x2, var8.y2, this.boundingBox.z1 + 1));
			}
		}

		for(var5 = 0; var5 < this.boundingBox.bbWidth(); var5 += 4) {
			var5 += var3.nextInt(this.boundingBox.bbWidth());
			if(var5 + 3 > this.boundingBox.bbWidth()) {
				break;
			}

			var7 = StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 + var5, this.boundingBox.y1 + var3.nextInt(var6) + 1, this.boundingBox.z2 + 1, 0, var4);
			if(var7 != null) {
				var8 = var7.getStructureBoundingBox();
				this.field_35356_a.add(new StructureBoundingBox(var8.x1, var8.y1, this.boundingBox.z2 - 1, var8.x2, var8.y2, this.boundingBox.z2));
			}
		}

		for(var5 = 0; var5 < this.boundingBox.bbDepth(); var5 += 4) {
			var5 += var3.nextInt(this.boundingBox.bbDepth());
			if(var5 + 3 > this.boundingBox.bbDepth()) {
				break;
			}

			var7 = StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x1 - 1, this.boundingBox.y1 + var3.nextInt(var6) + 1, this.boundingBox.z1 + var5, 1, var4);
			if(var7 != null) {
				var8 = var7.getStructureBoundingBox();
				this.field_35356_a.add(new StructureBoundingBox(this.boundingBox.x1, var8.y1, var8.z1, this.boundingBox.x1 + 1, var8.y2, var8.z2));
			}
		}

		for(var5 = 0; var5 < this.boundingBox.bbDepth(); var5 += 4) {
			var5 += var3.nextInt(this.boundingBox.bbDepth());
			if(var5 + 3 > this.boundingBox.bbDepth()) {
				break;
			}

			var7 = StructureMineshaftPieces.getNextComponent(var1, var2, var3, this.boundingBox.x2 + 1, this.boundingBox.y1 + var3.nextInt(var6) + 1, this.boundingBox.z1 + var5, 3, var4);
			if(var7 != null) {
				var8 = var7.getStructureBoundingBox();
				this.field_35356_a.add(new StructureBoundingBox(this.boundingBox.x2 - 1, var8.y1, var8.z1, this.boundingBox.x2, var8.y2, var8.z2));
			}
		}

	}

	public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
		if(this.isLiquidInStructureBoundingBox(var1, var3)) {
			return false;
		} else {
			this.fillWithBlocks(var1, var3, this.boundingBox.x1, this.boundingBox.y1, this.boundingBox.z1, this.boundingBox.x2, this.boundingBox.y1, this.boundingBox.z2, Block.dirt.blockID, 0, true);
			this.fillWithBlocks(var1, var3, this.boundingBox.x1, this.boundingBox.y1 + 1, this.boundingBox.z1, this.boundingBox.x2, Math.min(this.boundingBox.y1 + 3, this.boundingBox.y2), this.boundingBox.z2, 0, 0, false);
			Iterator var4 = this.field_35356_a.iterator();

			while(var4.hasNext()) {
				StructureBoundingBox var5 = (StructureBoundingBox)var4.next();
				this.fillWithBlocks(var1, var3, var5.x1, var5.y2 - 2, var5.z1, var5.x2, var5.y2, var5.z2, 0, 0, false);
			}

			this.func_35304_a(var1, var3, this.boundingBox.x1, this.boundingBox.y1 + 4, this.boundingBox.z1, this.boundingBox.x2, this.boundingBox.y2, this.boundingBox.z2, 0, false);
			return true;
		}
	}
}
