package com.lgbtdragons;

import net.minecraft.server.level.ServerLevel;

import java.util.ArrayList;

public class WorldController {

    public static final ArrayList<ServerLevel> serverLevels = new ArrayList<>();

    public static void AddWorld(ServerLevel Addserverlevel){
        if (Addserverlevel == null) {
            return;
        }
        serverLevels.add(Addserverlevel);
        LgbtDragons.LOGGER.info("Added world {}",Addserverlevel.dimension().identifier());
    }

}
