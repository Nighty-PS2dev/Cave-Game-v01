package net.minecraft.src;

public class ItemArmor extends Item {
	private static final int[] maxDamageArray = new int[]{11, 16, 15, 13};
	public final int armorType;
	public final int damageReduceAmount;
	public final int field_40252_bR;
	private final EnumArmorMaterial field_40251_bT;

	public ItemArmor(int var1, EnumArmorMaterial var2, int var3, int var4) {
		super(var1);
		this.field_40251_bT = var2;
		this.armorType = var4;
		this.field_40252_bR = var3;
		this.damageReduceAmount = var2.func_40495_b(var4);
		this.setMaxDamage(var2.func_40497_a(var4));
		this.maxStackSize = 1;
	}

	public int getItemEnchantability() {
		return this.field_40251_bT.getEnchantability();
	}

	static int[] func_40250_n() {
		return maxDamageArray;
	}
}
