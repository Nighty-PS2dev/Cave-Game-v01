package net.minecraft.src;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class EnchantmentHelper {
	private static final Random field_40647_a = new Random();
	private static final EnchantmentModifierDamage field_40645_b = new EnchantmentModifierDamage((Empty3)null);
	private static final EnchantmentModifierLiving field_40646_c = new EnchantmentModifierLiving((Empty3)null);

	private static int func_40638_b(int var0, ItemStack var1) {
		if(var1 == null) {
			return 0;
		} else {
			NBTTagList var2 = var1.func_40609_p();
			if(var2 == null) {
				return 0;
			} else {
				for(int var3 = 0; var3 < var2.tagCount(); ++var3) {
					short var4 = ((NBTTagCompound)var2.tagAt(var3)).getShort("id");
					short var5 = ((NBTTagCompound)var2.tagAt(var3)).getShort("lvl");
					if(var4 == var0) {
						return var5;
					}
				}

				return 0;
			}
		}
	}

	private static int func_40639_a(int var0, ItemStack[] var1) {
		int var2 = 0;
		ItemStack[] var3 = var1;
		int var4 = var1.length;

		for(int var5 = 0; var5 < var4; ++var5) {
			ItemStack var6 = var3[var5];
			int var7 = func_40638_b(var0, var6);
			if(var7 > var2) {
				var2 = var7;
			}
		}

		return var2;
	}

	private static void func_40627_a(IEnchantmentModifier var0, ItemStack var1) {
		if(var1 != null) {
			NBTTagList var2 = var1.func_40609_p();
			if(var2 != null) {
				for(int var3 = 0; var3 < var2.tagCount(); ++var3) {
					short var4 = ((NBTTagCompound)var2.tagAt(var3)).getShort("id");
					short var5 = ((NBTTagCompound)var2.tagAt(var3)).getShort("lvl");
					if(Enchantment.enchantmentsList[var4] != null) {
						var0.calculateModifier(Enchantment.enchantmentsList[var4], var5);
					}
				}

			}
		}
	}

	private static void func_40640_a(IEnchantmentModifier var0, ItemStack[] var1) {
		ItemStack[] var2 = var1;
		int var3 = var1.length;

		for(int var4 = 0; var4 < var3; ++var4) {
			ItemStack var5 = var2[var4];
			func_40627_a(var0, var5);
		}

	}

	public static int func_40634_a(InventoryPlayer var0, DamageSource var1) {
		field_40645_b.damageModifier = 0;
		field_40645_b.damageSource = var1;
		func_40640_a(field_40645_b, var0.armorInventory);
		if(field_40645_b.damageModifier > 25) {
			field_40645_b.damageModifier = 25;
		}

		return (field_40645_b.damageModifier + 1 >> 1) + field_40647_a.nextInt((field_40645_b.damageModifier >> 1) + 1);
	}

	public static int func_40641_a(InventoryPlayer var0, EntityLiving var1) {
		field_40646_c.livingModifier = 0;
		field_40646_c.entityLiving = var1;
		func_40627_a(field_40646_c, var0.getCurrentItem());
		return field_40646_c.livingModifier > 0 ? 1 + field_40647_a.nextInt(field_40646_c.livingModifier) : 0;
	}

	public static int func_40637_b(InventoryPlayer var0, EntityLiving var1) {
		return func_40638_b(Enchantment.knockback.effectId, var0.getCurrentItem());
	}

	public static int func_40636_c(InventoryPlayer var0, EntityLiving var1) {
		return func_40638_b(Enchantment.fireAspect.effectId, var0.getCurrentItem());
	}

	public static int func_40628_a(InventoryPlayer var0) {
		return func_40639_a(Enchantment.respiration.effectId, var0.armorInventory);
	}

	public static int func_40630_b(InventoryPlayer var0) {
		return func_40638_b(Enchantment.efficiency.effectId, var0.getCurrentItem());
	}

	public static int func_40643_c(InventoryPlayer var0) {
		return func_40638_b(Enchantment.unbreaking.effectId, var0.getCurrentItem());
	}

	public static boolean func_40644_d(InventoryPlayer var0) {
		return func_40638_b(Enchantment.silkTouch.effectId, var0.getCurrentItem()) > 0;
	}

	public static int getFortuneModifier(InventoryPlayer var0) {
		return func_40638_b(Enchantment.fortune.effectId, var0.getCurrentItem());
	}

	public static int func_40633_f(InventoryPlayer var0) {
		return func_40638_b(Enchantment.looting.effectId, var0.getCurrentItem());
	}

	public static boolean func_40632_g(InventoryPlayer var0) {
		return func_40639_a(Enchantment.aquaAffinity.effectId, var0.armorInventory) > 0;
	}

	public static int func_40642_a(Random var0, int var1, int var2, ItemStack var3) {
		Item var4 = var3.getItem();
		int var5 = var4.getItemEnchantability();
		if(var5 <= 0) {
			return 0;
		} else {
			if(var2 > 30) {
				var2 = 30;
			}

			var2 = 1 + var0.nextInt((var2 >> 1) + 1) + var0.nextInt(var2 + 1);
			int var6 = var0.nextInt(5) + var2;
			return var1 == 0 ? (var6 >> 1) + 1 : (var1 == 1 ? var6 * 2 / 3 + 1 : var6);
		}
	}

	public static List func_40629_a(Random var0, ItemStack var1, int var2) {
		Item var3 = var1.getItem();
		int var4 = var3.getItemEnchantability();
		if(var4 <= 0) {
			return null;
		} else {
			var4 = 1 + var0.nextInt((var4 >> 1) + 1) + var0.nextInt((var4 >> 1) + 1);
			int var5 = var4 + var2;
			float var6 = (var0.nextFloat() + var0.nextFloat() - 1.0F) * 0.25F;
			int var7 = (int)((float)var5 * (1.0F + var6) + 0.5F);
			ArrayList var8 = null;
			Map var9 = func_40631_a(var7, var1);
			if(var9 != null && !var9.isEmpty()) {
				EnchantmentData var10 = (EnchantmentData)WeightedRandom.func_35689_a(var0, var9.values());
				if(var10 != null) {
					var8 = new ArrayList();
					var8.add(var10);

					for(int var11 = var7 >> 1; var0.nextInt(50) <= var11; var11 >>= 1) {
						Iterator var12 = var9.keySet().iterator();

						while(var12.hasNext()) {
							Integer var13 = (Integer)var12.next();
							boolean var14 = true;
							Iterator var15 = var8.iterator();

							while(var15.hasNext()) {
								EnchantmentData var16 = (EnchantmentData)var15.next();
								if(!var16.field_40494_a.canApplyTogether(Enchantment.enchantmentsList[var13.intValue()])) {
									var14 = false;
									break;
								}
							}

							if(!var14) {
								var12.remove();
							}
						}

						if(!var9.isEmpty()) {
							EnchantmentData var17 = (EnchantmentData)WeightedRandom.func_35689_a(var0, var9.values());
							var8.add(var17);
						}
					}
				}
			}

			return var8;
		}
	}

	public static Map func_40631_a(int var0, ItemStack var1) {
		Item var2 = var1.getItem();
		HashMap var3 = null;
		Enchantment[] var4 = Enchantment.enchantmentsList;
		int var5 = var4.length;

		for(int var6 = 0; var6 < var5; ++var6) {
			Enchantment var7 = var4[var6];
			if(var7 != null && var7.type.canEnchantItem(var2)) {
				for(int var8 = var7.getMinLevel(); var8 <= var7.getMaxLevel(); ++var8) {
					if(var0 >= var7.getMinEnchantability(var8) && var0 <= var7.getMaxEnchantability(var8)) {
						if(var3 == null) {
							var3 = new HashMap();
						}

						var3.put(Integer.valueOf(var7.effectId), new EnchantmentData(var7, var8));
					}
				}
			}
		}

		return var3;
	}
}
