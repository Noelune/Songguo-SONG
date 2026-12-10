package com.songguomusic.app.player

import androidx.media3.common.Player
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlayerFactoryTest {
    @Test
    fun playModeMappingMatchesApplyPlayModeMatrix() {
        // (mode, lazyOnlineQueue) -> (shuffle, repeat)
        assertEquals(false to Player.REPEAT_MODE_ALL, PlayerFactory.playModeMapping(PlayMode.LIST_LOOP, lazyOnlineQueue = false))
        assertEquals(false to Player.REPEAT_MODE_OFF, PlayerFactory.playModeMapping(PlayMode.LIST_LOOP, lazyOnlineQueue = true))
        assertEquals(true to Player.REPEAT_MODE_ALL, PlayerFactory.playModeMapping(PlayMode.SHUFFLE, lazyOnlineQueue = false))
        assertEquals(true to Player.REPEAT_MODE_OFF, PlayerFactory.playModeMapping(PlayMode.SHUFFLE, lazyOnlineQueue = true))
        assertEquals(false to Player.REPEAT_MODE_ONE, PlayerFactory.playModeMapping(PlayMode.REPEAT_ONE, lazyOnlineQueue = false))
        assertEquals(false to Player.REPEAT_MODE_ONE, PlayerFactory.playModeMapping(PlayMode.REPEAT_ONE, lazyOnlineQueue = true))
    }

    @Test
    fun qualityMutationGuardTracksNesting() {
        val guard = QualityMutationGuard()
        assertFalse(guard.isActive)
        guard.run {
            assertTrue(guard.isActive)
            guard.run { assertTrue(guard.isActive) }
            assertTrue(guard.isActive)
        }
        assertFalse(guard.isActive)
    }

    @Test
    fun qualityMutationGuardReleasesOnException() {
        val guard = QualityMutationGuard()
        runCatching { guard.run { throw IllegalStateException("boom") } }
        assertFalse(guard.isActive)
        assertEquals(7, guard.run { 7 })
    }
}
