package net.minecraft.src;

public class EntityDragonBase extends EntityLiving {
	protected int field_40138_s = 100;

	public EntityDragonBase(World var1) {
		super(var1);
	}

	public int getMaxHealth() {
		return this.field_40138_s;
	}

	public boolean func_40136_a(DragonPart var1, DamageSource var2, int var3) {
		return this.attackEntityFrom(var2, var3);
	}

	public boolean attackEntityFrom(DamageSource var1, int var2) {
		return false;
	}

	protected boolean func_40137_e(DamageSource var1, int var2) {
		return super.attackEntityFrom(var1, var2);
	}
}
