package dev.dannytaylor.betafest.flattening.common.registry;

import dev.dannytaylor.betafest.flattening.common.util.Identifier;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;

public class FlattenedBlock extends Block {
	public final Identifier identifier;
	private Item item;

	public FlattenedBlock(Identifier id, Material material) {
		super(Registries.blocks.register(id), material);
		this.identifier = id;
		this.item = new FlattenedBlockItem(this.id);
	}

	public FlattenedBlock(Identifier id, int sprite, Material material) {
		super(Registries.blocks.register(id), sprite, material);
		this.identifier = id;
		this.item = new FlattenedBlockItem(this.id);
	}

	public FlattenedBlock setItem(ItemSetter item) {
		this.item = item.set(this);
		return this;
	}

	public Item getItem() {
		return this.item;
	}

	public FlattenedBlock registerItem() {
		if (Item.BY_ID[this.id] == null) {
			Item.BY_ID[this.id] = this.getItem();
			this.init();
		}
		return this;
	}

	@FunctionalInterface
	public interface ItemSetter {
		Item set(FlattenedBlock block);
	}
}
