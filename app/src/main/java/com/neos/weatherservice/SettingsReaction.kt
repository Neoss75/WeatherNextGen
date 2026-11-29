package com.neos.weatherservice

/** How the running service reacts to a change on the settings screen. Pure logic, unit-tested. */
object SettingsReaction {

    /** Where the weather files are written: the iGO folder (as a string) and which profiles. */
    data class Target(val folder: String?, val allProfiles: Boolean)

    /** Settings after which the current weather is fetched and written again right away. */
    private val CURRENT_KEYS = setOf(Prefs.KEY_UNITS, Prefs.KEY_ALL_PROFILES, Prefs.KEY_FOLDER, Prefs.KEY_INTERVAL)

    /** Settings that change weather_fin.txt. */
    private val DESTINATION_KEYS = setOf(Prefs.KEY_UNITS, Prefs.KEY_ALL_PROFILES, Prefs.KEY_FOLDER)

    /** True if [key] should wake the current-weather loop (the interval restarts its wait too). */
    fun wakesCurrent(key: String?) = key in CURRENT_KEYS

    /** True if [key] should wake the destination loop. */
    fun wakesDestination(key: String?) = key in DESTINATION_KEYS

    /**
     * Files that would be left with stale weather when the target changes from [old] to [new]:
     * the old folder when another one is chosen, or profiles 02–04 when writing to all of them is
     * turned off (clearing all four is fine: profile 01 is rewritten right after). Null if none.
     */
    fun toClear(old: Target, new: Target): Target? = when {
        old.folder == null -> null
        old.folder != new.folder -> old
        old.allProfiles && !new.allProfiles -> old
        else -> null
    }
}
