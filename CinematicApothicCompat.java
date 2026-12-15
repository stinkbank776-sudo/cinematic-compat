package com.cinematicapothic.compat;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/** All of the work happens in the mixins; this class only gives the mod an identity. */
@Mod(CinematicApothicCompat.MODID)
public class CinematicApothicCompat {
    public static final String MODID = "cinematic_apothic_compat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CinematicApothicCompat() {
        LOGGER.info("Cinematic Interactions x Apothic Enchanting fix loaded");
    }
}
