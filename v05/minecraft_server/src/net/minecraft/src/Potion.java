package net.minecraft.src;

public class Potion {
	public static final Potion[] potionTypes = new Potion[32];
	public static final Potion field_35453_b = null;
	public static final Potion moveSpeed = (new Potion(1, false, 8171462)).setPotionName("potion.moveSpeed").func_40589_a(0, 0);
	public static final Potion moveSlowdown = (new Potion(2, true, 5926017)).setPotionName("potion.moveSlowdown").func_40589_a(1, 0);
	public static final Potion digSpeed = (new Potion(3, false, 14270531)).setPotionName("potion.digSpeed").func_40589_a(2, 0).func_40591_a(1.5D);
	public static final Potion digSlowdown = (new Potion(4, true, 4866583)).setPotionName("potion.digSlowDown").func_40589_a(3, 0);
	public static final Potion damageBoost = (new Potion(5, false, 9643043)).setPotionName("potion.damageBoost").func_40589_a(4, 0);
	public static final Potion heal = (new PotionHealth(6, false, 16262179)).setPotionName("potion.heal");
	public static final Potion harm = (new PotionHealth(7, true, 4393481)).setPotionName("potion.harm");
	public static final Potion jump = (new Potion(8, false, 7889559)).setPotionName("potion.jump").func_40589_a(2, 1);
	public static final Potion confusion = (new Potion(9, true, 5578058)).setPotionName("potion.confusion").func_40589_a(3, 1).func_40591_a(0.25D);
	public static final Potion regenerationPotion = (new Potion(10, false, 13458603)).setPotionName("potion.regeneration").func_40589_a(7, 0).func_40591_a(0.25D);
	public static final Potion resistance = (new Potion(11, false, 10044730)).setPotionName("potion.resistance").func_40589_a(6, 1);
	public static final Potion fireResistancePotion = (new Potion(12, false, 14981690)).setPotionName("potion.fireResistance").func_40589_a(7, 1);
	public static final Potion waterBreathingPotion = (new Potion(13, false, 3035801)).setPotionName("potion.waterBreathing").func_40589_a(0, 2);
	public static final Potion invisibilityPotion = (new Potion(14, false, 8356754)).setPotionName("potion.invisibility").func_40589_a(0, 1).func_40590_e();
	public static final Potion blindnessPotion = (new Potion(15, true, 2039587)).setPotionName("potion.blindness").func_40589_a(5, 1).func_40591_a(0.25D);
	public static final Potion nightVisionPotion = (new Potion(16, false, 2039713)).setPotionName("potion.nightVision").func_40589_a(4, 1).func_40590_e();
	public static final Potion hungerPotion = (new Potion(17, true, 5797459)).setPotionName("potion.hunger").func_40589_a(1, 1);
	public static final Potion weaknessPotion = (new Potion(18, true, 4738376)).setPotionName("potion.weakness").func_40589_a(5, 0);
	public static final Potion poisonPotion = (new Potion(19, true, 5149489)).setPotionName("potion.poison").func_40589_a(6, 0).func_40591_a(0.25D);
	public static final Potion field_35465_v = null;
	public static final Potion field_35464_w = null;
	public static final Potion field_35474_x = null;
	public static final Potion field_35473_y = null;
	public static final Potion field_35472_z = null;
	public static final Potion field_35444_A = null;
	public static final Potion field_35445_B = null;
	public static final Potion field_35446_C = null;
	public static final Potion field_35440_D = null;
	public static final Potion field_35441_E = null;
	public static final Potion field_35442_F = null;
	public static final Potion field_35443_G = null;
	public final int potionId;
	private String potionName = "";
	private int field_40601_J = -1;
	private final boolean field_40602_K;
	private double field_40598_L;
	private boolean field_40599_M;
	private final int field_40600_N;

	protected Potion(int var1, boolean var2, int var3) {
		this.potionId = var1;
		potionTypes[var1] = this;
		this.field_40602_K = var2;
		if(var2) {
			this.field_40598_L = 0.5D;
		} else {
			this.field_40598_L = 1.0D;
		}

		this.field_40600_N = var3;
	}

	protected Potion func_40589_a(int var1, int var2) {
		this.field_40601_J = var1 + var2 * 8;
		return this;
	}

	public int func_40594_a() {
		return this.potionId;
	}

	public void func_35438_a(EntityLiving var1, int var2) {
		if(this.potionId == regenerationPotion.potionId) {
			if(var1.getEntityHealth() < var1.getMaxHealth()) {
				var1.heal(1);
			}
		} else if(this.potionId == poisonPotion.potionId) {
			if(var1.getEntityHealth() > 1) {
				var1.attackEntityFrom(DamageSource.magic, 1);
			}
		} else if(this.potionId == hungerPotion.potionId && var1 instanceof EntityPlayer) {
			((EntityPlayer)var1).addExhaustion(0.025F * (float)(var2 + 1));
		} else if((this.potionId != heal.potionId || var1.func_40100_at()) && (this.potionId != harm.potionId || !var1.func_40100_at())) {
			if(this.potionId == harm.potionId && !var1.func_40100_at() || this.potionId == heal.potionId && var1.func_40100_at()) {
				var1.attackEntityFrom(DamageSource.magic, 6 << var2);
			}
		} else {
			var1.heal(6 << var2);
		}

	}

	public void func_40588_a(EntityLiving var1, EntityLiving var2, int var3, double var4) {
		int var6;
		if((this.potionId != heal.potionId || var2.func_40100_at()) && (this.potionId != harm.potionId || !var2.func_40100_at())) {
			if(this.potionId == harm.potionId && !var2.func_40100_at() || this.potionId == heal.potionId && var2.func_40100_at()) {
				var6 = (int)(var4 * (double)(6 << var3) + 0.5D);
				if(var1 == null) {
					var2.attackEntityFrom(DamageSource.magic, var6);
				} else {
					var2.attackEntityFrom(DamageSource.func_40271_b(var2, var1), var6);
				}
			}
		} else {
			var6 = (int)(var4 * (double)(6 << var3) + 0.5D);
			var2.heal(var6);
		}

	}

	public boolean func_40595_b() {
		return false;
	}

	public boolean isReady(int var1, int var2) {
		if(this.potionId != regenerationPotion.potionId && this.potionId != poisonPotion.potionId) {
			return this.potionId == hungerPotion.potionId;
		} else {
			int var3 = 25 >> var2;
			return var3 > 0 ? var1 % var3 == 0 : true;
		}
	}

	public Potion setPotionName(String var1) {
		this.potionName = var1;
		return this;
	}

	public String func_40596_c() {
		return this.potionName;
	}

	protected Potion func_40591_a(double var1) {
		this.field_40598_L = var1;
		return this;
	}

	public double func_40592_d() {
		return this.field_40598_L;
	}

	public Potion func_40590_e() {
		this.field_40599_M = true;
		return this;
	}

	public boolean func_40593_f() {
		return this.field_40599_M;
	}

	public int func_40597_g() {
		return this.field_40600_N;
	}
}
