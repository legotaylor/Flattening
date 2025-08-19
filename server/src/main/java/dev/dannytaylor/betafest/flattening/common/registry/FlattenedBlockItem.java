package dev.dannytaylor.betafest.flattening.common.registry;

import dev.dannytaylor.betafest.flattening.common.util.Identifier;
import net.minecraft.item.BlockItem;

public class FlattenedBlockItem extends BlockItem {
	public FlattenedBlockItem(Identifier identifier) {
		this(Registries.blocks.getId(identifier));
	}
	public FlattenedBlockItem(int blockId) {
		super(blockId - 256);
	}
}
