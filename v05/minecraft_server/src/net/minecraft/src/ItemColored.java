package net.minecraft.src;

public class ItemColored extends ItemBlock {
	private final Block field_35421_a = Block.blocksList[this.func_35419_a()];
	private String[] field_41041_b;

	public ItemColored(int var1, boolean var2) {
		super(var1);
		if(var2) {
			this.setMaxDamage(0);
			this.setHasSubtypes(true);
		}

	}

	public int getMetadata(int var1) {
		return var1;
	}

	public ItemColored func_41040_a(String[] var1) {
		this.field_41041_b = var1;
		return this;
	}

	public String func_35407_a(ItemStack var1) {
		if(this.field_41041_b == null) {
			return super.func_35407_a(var1);
		} else {
			int var2 = var1.getItemDamage();
			return var2 >= 0 && var2 < this.field_41041_b.length ? super.func_35407_a(var1) + "." + this.field_41041_b[var2] : super.func_35407_a(var1);
		}
	}
}
