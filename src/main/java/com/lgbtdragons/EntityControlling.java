package com.lgbtdragons;

import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.WorldLoader;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

import java.util.ArrayList;

public class EntityControlling {

    public static void tick(MinecraftServer server){
        for (int i = 0; i < WorldController.serverLevels.size(); i++) {
            for (Entity entity : WorldController.serverLevels.get(i).getAllEntities()){
                if(entity.getType() == EntityType.ENDER_DRAGON){
                    entity.setCustomName(Component.literal("LGBT Dragon"));
                }
            }
        }
    }
}
