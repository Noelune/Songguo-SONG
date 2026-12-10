package com.songguomusic.app.player

import android.content.Context
import androidx.media3.common.C
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.audio.AudioSink
import androidx.media3.exoplayer.audio.DefaultAudioSink
import androidx.media3.exoplayer.audio.DefaultAudioTrackBufferSizeProvider
import androidx.media3.exoplayer.audio.AudioTrackAudioOutputProvider
import com.songguomusic.app.network.SongHttpClients

/** Pure construction of the ExoPlayer engine; extracted from PlayerController.buildPlayer verbatim. */
@UnstableApi
internal object PlayerFactory {

    fun renderersFactory(context: Context, spectrum: SpectrumProcessor): DefaultRenderersFactory =
        object : DefaultRenderersFactory(context) {
            override fun buildAudioSink(
                context: Context,
                enableFloatOutput: Boolean,
                enableAudioOutputPlaybackParams: Boolean,
            ): AudioSink {
                // Keep SONG's existing 1.4 PCM buffering policy during the engine migration.
                // 1.11 otherwise changes this to a fixed 500 ms output buffer.
                val audioOutput = AudioTrackAudioOutputProvider.Builder(context)
                    .setAudioTrackBufferSizeProvider(DefaultAudioTrackBufferSizeProvider.Builder()
                        .setPcmBufferMultiplicationFactor(4)
                        .setMinPcmBufferDurationUs(250_000)
                        .setMaxPcmBufferDurationUs(750_000)
                        .build())
                    .build()
                return VisualClockAudioSink(DefaultAudioSink.Builder(context)
                    .setAudioOutputProvider(audioOutput)
                    .setAudioProcessorChain(
                        DefaultAudioSink.DefaultAudioProcessorChain(spectrum)
                    )
                    .setEnableFloatOutput(enableFloatOutput)
                    .setEnableAudioOutputPlaybackParameters(enableAudioOutputPlaybackParams)
                    .build(), spectrum)
            }
        }

    // Seek responsiveness first: after a seek the player must resume quickly instead of
    // waiting for a full 2 s rebuffer cushion. 600 ms is enough to hide jitter on Wi-Fi/5G
    // while making drag-seek feel near-instant; steady playback still buffers ahead to 50 s.
    fun loadControl(): DefaultLoadControl = DefaultLoadControl.Builder()
        .setBufferDurationsMs(
            /* minBufferMs = */ 15_000,
            /* maxBufferMs = */ 50_000,
            /* bufferForPlaybackMs = */ 550,
            /* bufferForPlaybackAfterRebufferMs = */ 600,
        )
        .setPrioritizeTimeOverSizeThresholds(true)
        .build()

    /** (mode, lazyOnlineQueue) -> (shuffleEnabled, repeatMode); mirrors applyPlayMode mapping. */
    fun playModeMapping(mode: PlayMode, lazyOnlineQueue: Boolean): Pair<Boolean, Int> = when (mode) {
        PlayMode.SHUFFLE -> true to if (lazyOnlineQueue) Player.REPEAT_MODE_OFF else Player.REPEAT_MODE_ALL
        PlayMode.REPEAT_ONE -> false to Player.REPEAT_MODE_ONE
        PlayMode.LIST_LOOP -> false to if (lazyOnlineQueue) Player.REPEAT_MODE_OFF else Player.REPEAT_MODE_ALL
    }

    fun build(
        context: Context,
        spectrum: SpectrumProcessor,
        clients: SongHttpClients,
        allowConcurrentPlayback: Boolean,
        initialMode: PlayMode,
        lazyOnlineQueue: Boolean,
    ): ExoPlayer {
        val player = ExoPlayer.Builder(context, renderersFactory(context, spectrum))
            .setMediaSourceFactory(playbackMediaSourceFactory(context, clients))
            .setLoadControl(loadControl())
            // Preserve the existing position-update cadence for the native/Emily clock.
            // Dynamic scheduling is a separate behavior change from this library upgrade.
            .experimentalSetDynamicSchedulingEnabled(false)
            // Until the actual timeline is known, retain the Wi-Fi policy for online playback.
            .setWakeMode(C.WAKE_MODE_NETWORK)
            .setAudioAttributes(
                androidx.media3.common.AudioAttributes.Builder()
                    .setUsage(C.USAGE_MEDIA)
                    .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
                    .build(),
                /* handleAudioFocus = */ !allowConcurrentPlayback,
            )
            .setHandleAudioBecomingNoisy(true)
            .setSeekBackIncrementMs(10_000)
            .setSeekForwardIncrementMs(10_000)
            .build()
        // Controller may outlive a released service/player instance. Rebuilt Media3 state
        // must therefore inherit the remembered logical mode instead of reverting to loop.
        val (shuffle, repeat) = playModeMapping(initialMode, lazyOnlineQueue)
        player.shuffleModeEnabled = shuffle
        player.repeatMode = repeat
        return player
    }
}

/**
 * Depth guard for quality-switch MediaItem mutations. Media3 can synchronously report
 * ENDED/position=0 while replacing the current resource; those callbacks are not a track
 * boundary. Never hold this across URL resolution or DataStore suspension.
 */
internal class QualityMutationGuard {
    private var depth = 0

    val isActive: Boolean get() = depth > 0

    inline fun <T> run(block: () -> T): T {
        depth++
        return try { block() } finally { depth-- }
    }
}
