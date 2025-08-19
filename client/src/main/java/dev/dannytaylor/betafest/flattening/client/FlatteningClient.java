package dev.dannytaylor.betafest.flattening.client;

import dev.dannytaylor.betafest.flattening.common.registry.Registries;
import net.ornithemc.osl.entrypoints.api.ModInitializer;

public class FlatteningClient implements ModInitializer {
	@Override
	public void init() {
		Registries.bootstrap();
	}
}
