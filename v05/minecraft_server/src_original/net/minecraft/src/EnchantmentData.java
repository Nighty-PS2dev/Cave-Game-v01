package net.minecraft.src;

public class EnchantmentData extends WeightedRandomChoice {
	public final Enchantment field_40494_a;
	public final int field_40493_b;

	public EnchantmentData(Enchantment var1, int var2) {
		super(var1.getWeight());
		this.field_40494_a = var1;
		this.field_40493_b = var2;
	}
}
