package net.minecraft.src;

public final class WorldSettings {
	private final long seed;
	private final int gameType;
	private final boolean mapFeatures;
	private final boolean hardcoreEnabled;

	public WorldSettings(long var1, int var3, boolean var4, boolean var5) {
		this.seed = var1;
		this.gameType = var3;
		this.mapFeatures = var4;
		this.hardcoreEnabled = var5;
	}

	public long getSeed() {
		return this.seed;
	}

	public int getGameType() {
		return this.gameType;
	}

	public boolean getHardcoreEnabled() {
		return this.hardcoreEnabled;
	}

	public boolean getMapFeaturesEnabled() {
		return this.mapFeatures;
	}

	public static int validGameType(int var0) {
		switch(var0) {
		case 0:
		case 1:
			return var0;
		default:
			return 0;
		}
	}
}
