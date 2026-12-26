package net.minecraft.src;

public class DamageSource {
	public static DamageSource inFire = (new DamageSource("inFire")).func_40276_j();
	public static DamageSource onFire = (new DamageSource("onFire")).setDamageBypassesArmor().func_40276_j();
	public static DamageSource lava = (new DamageSource("lava")).func_40276_j();
	public static DamageSource inWall = (new DamageSource("inWall")).setDamageBypassesArmor();
	public static DamageSource drown = (new DamageSource("drown")).setDamageBypassesArmor();
	public static DamageSource starve = (new DamageSource("starve")).setDamageBypassesArmor();
	public static DamageSource cactus = new DamageSource("cactus");
	public static DamageSource fall = (new DamageSource("fall")).setDamageBypassesArmor();
	public static DamageSource outOfWorld = (new DamageSource("outOfWorld")).setDamageBypassesArmor().setDamageAllowedInCreativeMode();
	public static DamageSource generic = (new DamageSource("generic")).setDamageBypassesArmor();
	public static DamageSource explosion = new DamageSource("explosion");
	public static DamageSource magic = (new DamageSource("magic")).setDamageBypassesArmor();
	private boolean isBlockable = false;
	private boolean isDamageAllowedInCreativeMode = false;
	private float hungerDamage = 0.3F;
	private boolean field_40278_q;
	private boolean field_40277_r;
	public String damageType;

	public static DamageSource causeMobDamage(EntityLiving var0) {
		return new EntityDamageSource("mob", var0);
	}

	public static DamageSource causePlayerDamage(EntityPlayer var0) {
		return new EntityDamageSource("player", var0);
	}

	public static DamageSource causeArrowDamage(EntityArrow var0, Entity var1) {
		return (new EntityDamageSourceIndirect("arrow", var0, var1)).func_40273_c();
	}

	public static DamageSource causeFireballDamage(EntityFireball var0, Entity var1) {
		return (new EntityDamageSourceIndirect("fireball", var0, var1)).func_40276_j().func_40273_c();
	}

	public static DamageSource causeThrownDamage(Entity var0, Entity var1) {
		return (new EntityDamageSourceIndirect("thrown", var0, var1)).func_40273_c();
	}

	public static DamageSource func_40271_b(Entity var0, Entity var1) {
		return (new EntityDamageSourceIndirect("indirectMagic", var0, var1)).setDamageBypassesArmor();
	}

	public boolean func_40275_b() {
		return this.field_40277_r;
	}

	public DamageSource func_40273_c() {
		this.field_40277_r = true;
		return this;
	}

	public boolean unblockable() {
		return this.isBlockable;
	}

	public float getHungerDamage() {
		return this.hungerDamage;
	}

	public boolean canHarmInCreative() {
		return this.isDamageAllowedInCreativeMode;
	}

	protected DamageSource(String var1) {
		this.damageType = var1;
	}

	public Entity getSourceOfDamage() {
		return this.getEntity();
	}

	public Entity getEntity() {
		return null;
	}

	protected DamageSource setDamageBypassesArmor() {
		this.isBlockable = true;
		this.hungerDamage = 0.0F;
		return this;
	}

	protected DamageSource setDamageAllowedInCreativeMode() {
		this.isDamageAllowedInCreativeMode = true;
		return this;
	}

	protected DamageSource func_40276_j() {
		this.field_40278_q = true;
		return this;
	}

	public String func_35075_a(EntityPlayer var1) {
		return StatCollector.translateToLocalFormatted("death." + this.damageType, new Object[]{var1.username});
	}

	public boolean func_40272_k() {
		return this.field_40278_q;
	}

	public String func_40274_l() {
		return this.damageType;
	}
}
