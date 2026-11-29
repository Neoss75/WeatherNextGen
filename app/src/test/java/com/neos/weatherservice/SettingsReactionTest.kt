package com.neos.weatherservice

import com.neos.weatherservice.SettingsReaction.Clear
import com.neos.weatherservice.SettingsReaction.Target
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SettingsReactionTest {

    @Test fun `settings that change the files wake both loops`() {
        for (key in listOf(Prefs.KEY_UNITS, Prefs.KEY_ALL_PROFILES, Prefs.KEY_FOLDER)) {
            assertTrue(key, SettingsReaction.wakesCurrent(key))
            assertTrue(key, SettingsReaction.wakesDestination(key))
        }
    }

    @Test fun `a new interval wakes only the current weather`() {
        assertTrue(SettingsReaction.wakesCurrent(Prefs.KEY_INTERVAL))
        assertFalse(SettingsReaction.wakesDestination(Prefs.KEY_INTERVAL))
    }

    @Test fun `other settings wake nothing`() {
        for (key in listOf(Prefs.KEY_SOUND, Prefs.KEY_ANIMATIONS, Prefs.KEY_LAUNCH, Prefs.KEY_PACKAGE, null)) {
            assertFalse(SettingsReaction.wakesCurrent(key))
            assertFalse(SettingsReaction.wakesDestination(key))
        }
    }

    @Test fun `old folder is cleared when another one is chosen`() {
        val all = Target("content://a", allProfiles = true)
        assertEquals(Clear("content://a", listOf("01", "02", "03", "04")),
            SettingsReaction.toClear(all, Target("content://b", allProfiles = true)))
        val one = Target("content://a", allProfiles = false)
        assertEquals(Clear("content://a", listOf("01")), SettingsReaction.toClear(one, Target(null, allProfiles = false)))
    }

    @Test fun `turning off all profiles clears 02-04 and keeps 01`() {
        assertEquals(Clear("content://a", listOf("02", "03", "04")),
            SettingsReaction.toClear(Target("content://a", true), Target("content://a", false)))
    }

    @Test fun `nothing to clear otherwise`() {
        assertNull(SettingsReaction.toClear(Target(null, false), Target("content://a", false)))
        assertNull(SettingsReaction.toClear(Target("content://a", false), Target("content://a", true)))
        assertNull(SettingsReaction.toClear(Target("content://a", true), Target("content://a", true)))
    }
}
