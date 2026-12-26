package net.minecraft.src;

import java.util.Random;

public abstract class StructurePieceBlockSelector {
	protected int selectedBlockId;
	protected int selectedBlockMetaData;

	public abstract void selectBlocks(Random var1, int var2, int var3, int var4, boolean var5);

	public int func_35566_a() {
		return this.selectedBlockId;
	}

	public int func_35567_b() {
		return this.selectedBlockMetaData;
	}
}
