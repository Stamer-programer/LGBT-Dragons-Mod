package com.lgbtdragons;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.minecraft.resources.Identifier;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LgbtDragons implements ModInitializer {
	public static final String MOD_ID = "lgbt-dragons";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Started Initializing Lgbt Dragons");

		ServerTickEvents.START_SERVER_TICK.register(server -> {
			EntityControlling.tick(server);
		});


		ServerWorldEvents.LOAD.register((server, world) -> {
			System.out.println("Loaded world: " + world.dimension().identifier());
			WorldController.AddWorld(world);
		});

		LOGGER.info("Initialized Lgbt Dragons");



	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
