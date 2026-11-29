package com.taczguerilla;

import com.taczguerilla.registry.ModEntities;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class GuerillaVsTacz implements ModInitializer {
    public static final String MOD_ID = "tacz_guerilla";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitialize() {
        ModEntities.register();
        LOGGER.info("Registered experimental guerrilla rifleman.");
    }
}
