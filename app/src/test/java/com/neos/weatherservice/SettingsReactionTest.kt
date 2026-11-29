package com.neos.weatherservice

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
        val old = Target("content://a", allProfiles = true)
        assertEquals(old, SettingsReaction.toClear(old, Target("content://b", allProfiles = true)))
        assertEquals(old, SettingsReaction.toClear(old, Target(null, allProfiles = true)))
    }

    @Test fun `other profiles are cleared when writing to all of them is turned off`() {
        val old = Target("content://a", allProfiles = true)
        assertEquals(old, SettingsReaction.toClear(old, Target("content://a", allProfiles = false)))
    }

    @Test fun `nothing to clear otherwise`() {
        assertNull(SettingsReaction.toClear(Target(null, false), Target("content://a", false)))
        assertNull(SettingsReaction.toClear(Target("content://a", false), Target("content://a", true)))
        assertNull(SettingsReaction.toClear(Target("content://a", true), Target("content://a", true)))
    }
}
