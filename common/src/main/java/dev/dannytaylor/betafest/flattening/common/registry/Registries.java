package dev.dannytaylor.betafest.flattening.common.registry;

public class Registries {
	public final static Registry blocks;
	public final static Registry items;
	public static void bootstrap() {}
	static {
		blocks = new Registry("blocks", 97, 255);
		items = new Registry("items", 360, 32000);
	}
}
