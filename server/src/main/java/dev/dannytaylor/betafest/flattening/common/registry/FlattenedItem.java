package dev.dannytaylor.betafest.flattening.common.registry;

import dev.dannytaylor.betafest.flattening.common.util.Identifier;
import net.minecraft.item.Item;

public class FlattenedItem extends Item {
	public FlattenedItem(Identifier id) {
		super(Registries.items.register(id));
	}
}
