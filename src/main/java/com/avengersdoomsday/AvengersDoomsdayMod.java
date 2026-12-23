package com.avengersdoomsday;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AvengersDoomsdayMod implements ModInitializer {
    public static final String MOD_ID = "avengers_doomsday";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Avengers: Doomsday inicializado.");
    }
}
