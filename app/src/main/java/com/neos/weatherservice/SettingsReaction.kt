package com.neos.weatherservice

import com.neos.weatherservice.igo.IgoFormat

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

    /** Profiles of an iGO folder to clear. */
    data class Clear(val folder: String, val profiles: List<String>)

    /**
     * Files that would be left with stale weather when the target changes from [old] to [new]:
     * every profile written in the old folder when another one is chosen, or profiles 02–04 when
     * writing to all of them is turned off. Profile 01 then keeps its weather until the next
     * update, even if that fails. Null if nothing is left behind.
     */
    fun toClear(old: Target, new: Target): Clear? = when {
        old.folder == null -> null
        old.folder != new.folder -> Clear(old.folder, IgoFormat.profiles(old.allProfiles))
        old.allProfiles && !new.allProfiles -> Clear(old.folder, IgoFormat.ALL_PROFILES - IgoFormat.profiles(false).toSet())
        else -> null
    }
}
