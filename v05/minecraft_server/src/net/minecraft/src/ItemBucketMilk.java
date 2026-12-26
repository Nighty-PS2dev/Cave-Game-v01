package net.minecraft.src;

public class ItemBucketMilk extends Item {
	public ItemBucketMilk(int var1) {
		super(var1);
		this.setMaxStackSize(1);
	}

	public ItemStack onFoodEaten(ItemStack var1, World var2, EntityPlayer var3) {
		--var1.stackSize;
		if(!var2.singleplayerWorld) {
			var3.func_40089_ar();
		}

		return var1.stackSize <= 0 ? new ItemStack(Item.bucketEmpty) : var1;
	}

	public int getMaxItemUseDuration(ItemStack var1) {
		return 32;
	}

	public EnumAction func_35406_b(ItemStack var1) {
		return EnumAction.drink;
	}

	public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
		var3.func_35201_a(var1, this.getMaxItemUseDuration(var1));
		return var1;
	}
}
