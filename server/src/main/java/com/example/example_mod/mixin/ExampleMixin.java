package com.example.example_mod.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.MinecraftServer;

@Mixin(MinecraftServer.class)
public class ExampleMixin {
	@Inject(method = "main", at = @At("HEAD"))
	private static void exampleMod$onInit(CallbackInfo ci) {
		System.out.println("This line is printed by an example mod mixin!");
	}
}
