package dev.dannytaylor.betafest.flattening.server;

import dev.dannytaylor.betafest.flattening.common.registry.Registries;
import net.ornithemc.osl.entrypoints.api.server.ServerModInitializer;

public class FlatteningServer implements ServerModInitializer {
	@Override
	public void initServer() {
		Registries.bootstrap();
	}
}
