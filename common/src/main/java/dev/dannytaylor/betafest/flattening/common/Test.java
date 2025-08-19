package dev.dannytaylor.betafest.flattening.common;

import dev.dannytaylor.betafest.flattening.common.registry.FlattenedBlock;
import dev.dannytaylor.betafest.flattening.common.registry.FlattenedItem;
import dev.dannytaylor.betafest.flattening.common.util.Identifier;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;

public class Test {
	public static final Block testBlock;
	public static final Item testItem;
	public static void bootstrap() {
	}
	static {
		testBlock = new FlattenedBlock(Identifier.of("test_block"), 0, Material.WOOL).setItem((block) -> block.getItem().setMaxStackSize(16)).registerItem();
		testItem = new FlattenedItem(Identifier.of("test_item")).setSprite(15, 0);
	}
}
