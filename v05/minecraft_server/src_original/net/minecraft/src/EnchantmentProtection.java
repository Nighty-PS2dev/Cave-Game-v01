package net.minecraft.src;

public class EnchantmentProtection extends Enchantment {
	private static final String[] field_40378_w = new String[]{"all", "fire", "fall", "explosion", "projectile"};
	private static final int[] field_40382_x = new int[]{1, 10, 5, 5, 3};
	private static final int[] field_40381_y = new int[]{16, 8, 6, 8, 6};
	private static final int[] field_40380_z = new int[]{20, 12, 10, 12, 15};
	public final int field_40379_a;

	public EnchantmentProtection(int var1, int var2, int var3) {
		super(var1, var2, EnumEnchantmentType.armor);
		this.field_40379_a = var3;
		if(var3 == 2) {
			this.type = EnumEnchantmentType.armor_feet;
		}

	}

	public int getMinEnchantability(int var1) {
		return field_40382_x[this.field_40379_a] + (var1 - 1) * field_40381_y[this.field_40379_a];
	}

	public int getMaxEnchantability(int var1) {
		return this.getMinEnchantability(var1) + field_40380_z[this.field_40379_a];
	}

	public int getMaxLevel() {
		return 4;
	}

	public int calcModifierDamage(int var1, DamageSource var2) {
		if(var2.canHarmInCreative()) {
			return 0;
		} else {
			int var3 = (6 + var1 * var1) / 2;
			return this.field_40379_a == 0 ? var3 : (this.field_40379_a == 1 && var2.func_40272_k() ? var3 : (this.field_40379_a == 2 && var2 == DamageSource.fall ? var3 * 2 : (this.field_40379_a == 3 && var2 == DamageSource.explosion ? var3 : (this.field_40379_a == 4 && var2.func_40275_b() ? var3 : 0))));
		}
	}

	public boolean canApplyTogether(Enchantment var1) {
		if(var1 instanceof EnchantmentProtection) {
			EnchantmentProtection var2 = (EnchantmentProtection)var1;
			return var2.field_40379_a == this.field_40379_a ? false : this.field_40379_a == 2 || var2.field_40379_a == 2;
		} else {
			return super.canApplyTogether(var1);
		}
	}
}
