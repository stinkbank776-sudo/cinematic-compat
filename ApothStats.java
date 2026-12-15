package com.cinematicapothic.compat.client;

import com.cinematicapothic.compat.CinematicApothicCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.world.inventory.AbstractContainerMenu;

/**
 * Reads the stats of an Apothic Enchanting table menu. The menu keeps them in a protected field with no getter, so
 * this uses reflection and needs no compile-time dependency on Apothic. If anything about Apothic's layout differs
 * it logs once and quietly turns itself off.
 */
final class ApothStats {
    private ApothStats() {}

    record Snapshot(float eterna, float quanta, float arcana, int clues, boolean stable, boolean treasure) {}

    private static final String MENU = "dev.shadowsoffire.apothic_enchanting.table.ApothEnchantmentMenu";
    private static final Map<String, Method> METHODS = new HashMap<>();
    private static Field statsField;
    private static boolean broken;

    @Nullable
    static Snapshot read(@Nullable AbstractContainerMenu menu) {
        if (menu == null || broken) {
            return null;
        }
        Class<?> menuClass = null;
        for (Class<?> k = menu.getClass(); k != null; k = k.getSuperclass()) {
            if (k.getName().equals(MENU)) {
                menuClass = k;
                break;
            }
        }
        if (menuClass == null) {
            return null;
        }
        try {
            if (statsField == null) {
                statsField = menuClass.getDeclaredField("stats");
                statsField.setAccessible(true);
            }
            Object stats = statsField.get(menu);
            if (stats == null) {
                return null;
            }
            return new Snapshot(
                    ((Number) call(stats, "eterna")).floatValue(),
                    ((Number) call(stats, "quanta")).floatValue(),
                    ((Number) call(stats, "arcana")).floatValue(),
                    ((Number) call(stats, "clues")).intValue(),
                    (Boolean) call(stats, "stable"),
                    (Boolean) call(stats, "treasure"));
        } catch (ReflectiveOperationException | RuntimeException e) {
            broken = true;
            CinematicApothicCompat.LOGGER.warn("Could not read Apothic Enchanting table stats; the stat overlay is off", e);
            return null;
        }
    }

    private static Object call(Object target, String name) throws ReflectiveOperationException {
        Method method = METHODS.get(name);
        if (method == null) {
            method = target.getClass().getMethod(name);
            METHODS.put(name, method);
        }
        return method.invoke(target);
    }
}
