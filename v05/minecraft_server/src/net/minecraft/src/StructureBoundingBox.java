package net.minecraft.src;

public class StructureBoundingBox {
	public int x1;
	public int y1;
	public int z1;
	public int x2;
	public int y2;
	public int z2;

	public StructureBoundingBox() {
	}

	public static StructureBoundingBox func_35672_a() {
		return new StructureBoundingBox(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
	}

	public static StructureBoundingBox func_35663_a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
		switch(var9) {
		case 0:
			return new StructureBoundingBox(var0 + var3, var1 + var4, var2 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var8 - 1 + var5);
		case 1:
			return new StructureBoundingBox(var0 - var8 + 1 + var5, var1 + var4, var2 + var3, var0 + var5, var1 + var7 - 1 + var4, var2 + var6 - 1 + var3);
		case 2:
			return new StructureBoundingBox(var0 + var3, var1 + var4, var2 - var8 + 1 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var5);
		case 3:
			return new StructureBoundingBox(var0 + var5, var1 + var4, var2 + var3, var0 + var8 - 1 + var5, var1 + var7 - 1 + var4, var2 + var6 - 1 + var3);
		default:
			return new StructureBoundingBox(var0 + var3, var1 + var4, var2 + var5, var0 + var6 - 1 + var3, var1 + var7 - 1 + var4, var2 + var8 - 1 + var5);
		}
	}

	public StructureBoundingBox(StructureBoundingBox var1) {
		this.x1 = var1.x1;
		this.y1 = var1.y1;
		this.z1 = var1.z1;
		this.x2 = var1.x2;
		this.y2 = var1.y2;
		this.z2 = var1.z2;
	}

	public StructureBoundingBox(int var1, int var2, int var3, int var4, int var5, int var6) {
		this.x1 = var1;
		this.y1 = var2;
		this.z1 = var3;
		this.x2 = var4;
		this.y2 = var5;
		this.z2 = var6;
	}

	public StructureBoundingBox(int var1, int var2, int var3, int var4) {
		this.x1 = var1;
		this.y1 = 0;
		this.z1 = var2;
		this.x2 = var3;
		this.y2 = 65536;
		this.z2 = var4;
	}

	public boolean canFitInside(StructureBoundingBox var1) {
		return this.x2 >= var1.x1 && this.x1 <= var1.x2 && this.z2 >= var1.z1 && this.z1 <= var1.z2 && this.y2 >= var1.y1 && this.y1 <= var1.y2;
	}

	public boolean isInBbArea(int var1, int var2, int var3, int var4) {
		return this.x2 >= var1 && this.x1 <= var3 && this.z2 >= var2 && this.z1 <= var4;
	}

	public void expandTo(StructureBoundingBox var1) {
		this.x1 = Math.min(this.x1, var1.x1);
		this.y1 = Math.min(this.y1, var1.y1);
		this.z1 = Math.min(this.z1, var1.z1);
		this.x2 = Math.max(this.x2, var1.x2);
		this.y2 = Math.max(this.y2, var1.y2);
		this.z2 = Math.max(this.z2, var1.z2);
	}

	public void offset(int var1, int var2, int var3) {
		this.x1 += var1;
		this.y1 += var2;
		this.z1 += var3;
		this.x2 += var1;
		this.y2 += var2;
		this.z2 += var3;
	}

	public boolean isInBbVolume(int var1, int var2, int var3) {
		return var1 >= this.x1 && var1 <= this.x2 && var3 >= this.z1 && var3 <= this.z2 && var2 >= this.y1 && var2 <= this.y2;
	}

	public int bbWidth() {
		return this.x2 - this.x1 + 1;
	}

	public int bbHeight() {
		return this.y2 - this.y1 + 1;
	}

	public int bbDepth() {
		return this.z2 - this.z1 + 1;
	}

	public int func_40623_e() {
		return this.x1 + (this.x2 - this.x1 + 1) / 2;
	}

	public int func_40622_f() {
		return this.y1 + (this.y2 - this.y1 + 1) / 2;
	}

	public int func_40624_g() {
		return this.z1 + (this.z2 - this.z1 + 1) / 2;
	}

	public String toString() {
		return "(" + this.x1 + ", " + this.y1 + ", " + this.z1 + "; " + this.x2 + ", " + this.y2 + ", " + this.z2 + ")";
	}
}
