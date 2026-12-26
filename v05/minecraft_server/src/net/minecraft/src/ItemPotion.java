package net.minecraft.src;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class ItemPotion extends Item {
	private HashMap field_40257_a = new HashMap();

	public ItemPotion(int var1) {
		super(var1);
		this.setMaxStackSize(1);
		this.setHasSubtypes(true);
		this.setMaxDamage(0);
	}

	public List func_40256_b(ItemStack var1) {
		return this.func_40255_b(var1.getItemDamage());
	}

	public List func_40255_b(int var1) {
		List var2 = (List)this.field_40257_a.get(Integer.valueOf(var1));
		if(var2 == null) {
			var2 = PotionHelper.func_40550_a(var1, false);
			this.field_40257_a.put(Integer.valueOf(var1), var2);
		}

		return var2;
	}

	public ItemStack onFoodEaten(ItemStack var1, World var2, EntityPlayer var3) {
		--var1.stackSize;
		if(!var2.singleplayerWorld) {
			List var4 = this.func_40256_b(var1);
			if(var4 != null) {
				Iterator var5 = var4.iterator();

				while(var5.hasNext()) {
					PotionEffect var6 = (PotionEffect)var5.next();
					var3.func_35182_d(new PotionEffect(var6));
				}
			}
		}

		if(var1.stackSize <= 0) {
			return new ItemStack(Item.glassBottle);
		} else {
			var3.inventory.addItemStackToInventory(new ItemStack(Item.glassBottle));
			return var1;
		}
	}

	public int getMaxItemUseDuration(ItemStack var1) {
		return 32;
	}

	public EnumAction func_35406_b(ItemStack var1) {
		return EnumAction.drink;
	}

	public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
		if(func_40254_c(var1.getItemDamage())) {
			--var1.stackSize;
			var2.playSoundAtEntity(var3, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
			if(!var2.singleplayerWorld) {
				var2.entityJoinedWorld(new EntityPotion(var2, var3, var1.getItemDamage()));
			}

			return var1;
		} else {
			var3.func_35201_a(var1, this.getMaxItemUseDuration(var1));
			return var1;
		}
	}

	public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, int var4, int var5, int var6, int var7) {
		return false;
	}

	public static boolean func_40254_c(int var0) {
		return (var0 & 16384) != 0;
	}
}
