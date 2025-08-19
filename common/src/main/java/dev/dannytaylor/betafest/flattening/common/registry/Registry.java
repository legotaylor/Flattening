package dev.dannytaylor.betafest.flattening.common.registry;

import dev.dannytaylor.betafest.flattening.common.util.Identifier;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtList;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

public class Registry {
	private final List<Entry> registry;
	private int next;
	private final int max;
	private final String id;
	private final File file;

	public Registry(String id, int start, int max) {
		this("flattening", id, start, max);
	}

	public Registry(String namespace, String id, int start, int max) {
		this.registry = new ArrayList<>();
		this.next = start;
		this.id = id;
		this.max = max;
		this.file = new File(namespace + ".dat");
		load();
	}

	private void load() {
		if (!this.file.exists()) {
			save();
			return;
		}
		try (FileInputStream in = new FileInputStream(file)) {
			NbtCompound root = NbtIo.readCompressed(in);
			if (root == null) return;

			NbtList list = root.getList(this.id);
			this.registry.clear();

			for (int i = 0; i < list.size(); i++) {
				NbtCompound tag = (NbtCompound) list.get(i);
				Identifier identifier = Identifier.of(tag.getString("identifier"));
				int numeric = tag.getInt("id");
				this.registry.add(new Entry(identifier, numeric));
				if (numeric >= this.next) {
					this.next = numeric + 1;
					if (!isValid()) break;
				}
			}
		} catch (Exception error) {
			System.out.println("[Flattening] Error loading " + this.id + " registry: " + error.getLocalizedMessage());
		}
	}

	private boolean isValid() {
		boolean valid = this.next < this.max;
		if (!valid) {
			System.out.println("[Flattening] " + this.next + " is not a valid id, max: " + this.max);
		}
		return valid;
	}

	private void save() {
		try {
			NbtCompound root;
			if (this.file.exists()) {
				try (FileInputStream in = new FileInputStream(file)) {
					root = NbtIo.readCompressed(in);
				}
			} else {
				root = new NbtCompound();
			}

			NbtList list = new NbtList();
			for (Entry entry : this.registry) {
				NbtCompound tag = new NbtCompound();
				tag.putString("identifier", entry.identifier().toString());
				tag.putInt("id", entry.id());
				list.add(tag);
			}

			root.put(this.id, list);

			try (FileOutputStream out = new FileOutputStream(file)) {
				NbtIo.writeCompressed(root, out);
			}
		} catch (Exception error) {
			System.out.println("[Flattening] Error saving " + this.id + " registry: " + error.getLocalizedMessage());
		}
	}


	protected int register(Identifier identifier) {
		if (!isValid()) return -1;
		for (Entry entry : registry) {
			if (entry.identifier().equals(identifier)) {
				return entry.id();
			}
		}
		int id = this.next++;
		this.registry.add(new Entry(identifier, id));
		save();
		return id;
	}

	public int getId(Identifier identifier) {
		for (Entry entry : registry) {
			if (entry.identifier().equals(identifier)) {
				return entry.id();
			}
		}
		return -1;
	}

	public Identifier getId(int id) {
		for (Entry entry : registry) {
			if (entry.id() == id) {
				return entry.identifier();
			}
		}
		return null;
	}

	public boolean exists(Identifier identifier) {
		return getId(identifier) != -1;
	}

	public boolean exists(int id) {
		return getId(id) != null;
	}

	public List<Entry> getRegistry() {
		return new ArrayList<>(this.registry);
	}

	public record Entry(Identifier identifier, int id) {}
}
