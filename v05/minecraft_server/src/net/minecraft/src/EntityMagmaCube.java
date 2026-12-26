package net.minecraft.src;

public class EntityMagmaCube extends EntitySlime {
	public EntityMagmaCube(World var1) {
		super(var1);
		this.texture = "/mob/lava.png";
		this.isImmuneToFire = true;
		this.field_35194_aj = 0.2F;
	}

	public boolean getCanSpawnHere() {
		return this.worldObj.difficultySetting > 0 && this.worldObj.checkIfAABBIsClear(this.boundingBox) && this.worldObj.getCollidingBoundingBoxes(this, this.boundingBox).size() == 0 && !this.worldObj.getIsAnyLiquid(this.boundingBox);
	}

	protected int func_40092_O() {
		return this.getSlimeSize() * 3;
	}

	public float getEntityBrightness(float var1) {
		return 1.0F;
	}

	protected String func_40120_w() {
		return "flame";
	}

	protected EntitySlime func_40114_y() {
		return new EntityMagmaCube(this.worldObj);
	}

	protected int getDropItemId() {
		return 0;
	}

	public boolean func_40035_z() {
		return false;
	}

	protected int func_40115_A() {
		return super.func_40115_A() * 4;
	}

	protected void func_40116_B() {
		this.field_40122_a *= 0.9F;
	}

	protected void jump() {
		this.motionY = (double)(0.42F + (float)this.getSlimeSize() * 0.1F);
		this.isAirBorne = true;
	}

	protected void fall(float var1) {
	}

	protected boolean func_40119_C() {
		return true;
	}

	protected int func_40113_D() {
		return super.func_40113_D() + 2;
	}

	protected String getHurtSound() {
		return "mob.slime";
	}

	protected String getDeathSound() {
		return "mob.slime";
	}

	protected String func_40118_E() {
		return this.getSlimeSize() > 1 ? "mob.magmacube.big" : "mob.magmacube.small";
	}

	public boolean handleLavaMovement() {
		return false;
	}

	protected boolean func_40121_G() {
		return true;
	}
}
