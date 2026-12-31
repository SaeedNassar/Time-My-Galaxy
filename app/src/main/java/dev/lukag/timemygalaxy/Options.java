package dev.lukag.timemygalaxy;

import android.content.Context;
import android.content.SharedPreferences;

/** The run options both the manual run and the boot run have to agree on. */
final class Options {

    private static final String PREFS = "wroot-ui";
    private static final String PREF_DISABLE_MODULES = "disable-modules";
    private static final String PREF_SOFT_REBOOT = "auto-soft-reboot";
    private static final String PREF_FORCE_DIRTYFRAG = "force-dirtyfrag";
    private static final String PREF_SUSFS_LKM = "susfs-lkm";
    private static final String PREF_SUSFS_PARAMS = "susfs-params";
    private static final String SUSFS_PARAMS_DEFAULT = "";

    private Options() {
    }

    static boolean disableModules(Context context) {
        return prefs(context).getBoolean(PREF_DISABLE_MODULES, false);
    }

    static void setDisableModules(Context context, boolean value) {
        prefs(context).edit().putBoolean(PREF_DISABLE_MODULES, value).apply();
    }

    static boolean softReboot(Context context) {
        return prefs(context).getBoolean(PREF_SOFT_REBOOT, false);
    }

    static void setSoftReboot(Context context, boolean value) {
        prefs(context).edit().putBoolean(PREF_SOFT_REBOOT, value).apply();
    }

    /** Offers the DirtyFrag path even where it would not be offered by default. */
    static boolean forceDirtyFrag(Context context) {
        return prefs(context).getBoolean(PREF_FORCE_DIRTYFRAG, false);
    }

    static void setForceDirtyFrag(Context context, boolean value) {
        prefs(context).edit().putBoolean(PREF_FORCE_DIRTYFRAG, value).apply();
    }

    /** Loads the optional Samsung-patched SUSFS LKM once root is up. */
    static boolean susfsLkm(Context context) {
        return prefs(context).getBoolean(PREF_SUSFS_LKM, false);
    }

    static void setSusfsLkm(Context context, boolean value) {
        prefs(context).edit().putBoolean(PREF_SUSFS_LKM, value).apply();
    }

    /** Parameters passed to susfs_insmod; empty means none. */
    static String susfsParams(Context context) {
        return prefs(context).getString(PREF_SUSFS_PARAMS, SUSFS_PARAMS_DEFAULT);
    }

    static void setSusfsParams(Context context, String value) {
        prefs(context).edit().putString(PREF_SUSFS_PARAMS, value).apply();
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
