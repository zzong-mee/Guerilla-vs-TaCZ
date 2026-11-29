package com.taczguerilla;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Initial entrypoint for Guerilla vs TaCZ.
 *
 * Planned TaCZ features are intentionally not registered until they can be
 * verified against the exact Minecraft 26.3 API and on a dedicated server.
 */
public final class GuerillaVsTacz implements ModInitializer {
    public static final String MOD_ID = "tacz_guerilla";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Guerilla vs TaCZ initialized (experimental scaffold).");
    }
}
