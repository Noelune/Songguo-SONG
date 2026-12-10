package com.songguomusic.app.ui

import android.net.Uri
import androidx.compose.ui.unit.dp
import com.songguomusic.app.data.model.MusicSource
import com.songguomusic.app.ui.screens.catalog.CatalogRoutes

object Routes {
    const val ROOT = "root"
    const val LIBRARY = "library"
    const val SETTINGS = "settings"
    const val SEARCH = "search"
    const val PLAYER = "player"
    const val IMMERSIVE = "immersive"
    const val DAILY_PATTERN = "daily/{source}"
    const val DAILY_COLLECTION_PATTERN = "daily/{source}/{collection}"
    const val LISTENING_HISTORY = "listening_history"
    const val PLAYLIST_PATTERN = "playlist/{playlistId}"
    const val NETEASE_PLAYLIST_PATTERN = "netease_playlist/{playlistId}"
    const val PLATFORM_PLAYLIST_PATTERN = "platform_playlist/{source}/{playlistId}"

    fun playlist(id: Long) = "playlist/$id"
    fun neteasePlaylist(id: Long) = "netease_playlist/$id"
    fun platformPlaylist(source: String, id: String) = "platform_playlist/$source/${Uri.encode(id)}"
    fun daily(source: MusicSource) = "daily/${source.name}"
    fun recommendation(source: MusicSource, collection: String) = "daily/${source.name}/$collection"
}

internal val DailyRecommendationPageRoutes = setOf(Routes.DAILY_PATTERN, Routes.DAILY_COLLECTION_PATTERN)

internal val SourceCardPageRoutes = setOf(
    Routes.LIBRARY, Routes.SETTINGS, Routes.DAILY_PATTERN, Routes.DAILY_COLLECTION_PATTERN, Routes.LISTENING_HISTORY,
    Routes.PLAYLIST_PATTERN, Routes.NETEASE_PLAYLIST_PATTERN, Routes.PLATFORM_PLAYLIST_PATTERN,
)
internal val SourceExpandedPageRoutes = SourceCardPageRoutes + setOf(
    CatalogRoutes.SONG_PATTERN, CatalogRoutes.ARTIST_PATTERN, CatalogRoutes.ALBUM_PATTERN, Routes.IMMERSIVE,
)
internal val SharedCoverBackgroundRoutes = setOf(
    Routes.LIBRARY, Routes.SETTINGS, Routes.SEARCH, Routes.LISTENING_HISTORY,
    Routes.PLAYLIST_PATTERN, Routes.NETEASE_PLAYLIST_PATTERN, Routes.PLATFORM_PLAYLIST_PATTERN,
    CatalogRoutes.SONG_PATTERN, CatalogRoutes.ARTIST_PATTERN, CatalogRoutes.ALBUM_PATTERN,
)
internal val CustomBackgroundPageRoutes = setOf(
    Routes.ROOT, Routes.SETTINGS, Routes.DAILY_PATTERN, Routes.DAILY_COLLECTION_PATTERN,
    Routes.LISTENING_HISTORY,
    CatalogRoutes.SONG_PATTERN, CatalogRoutes.ARTIST_PATTERN, CatalogRoutes.ALBUM_PATTERN,
    Routes.PLAYLIST_PATTERN, Routes.NETEASE_PLAYLIST_PATTERN, Routes.PLATFORM_PLAYLIST_PATTERN,
)

internal fun usesCoverAmbientRoute(route: String?): Boolean = route in setOf(
    Routes.ROOT, Routes.LIBRARY, Routes.SETTINGS, Routes.SEARCH, Routes.PLAYER, Routes.IMMERSIVE, Routes.DAILY_PATTERN, Routes.DAILY_COLLECTION_PATTERN, Routes.LISTENING_HISTORY,
    Routes.PLAYLIST_PATTERN, Routes.NETEASE_PLAYLIST_PATTERN, Routes.PLATFORM_PLAYLIST_PATTERN,
    CatalogRoutes.ARTIST_PATTERN, CatalogRoutes.ALBUM_PATTERN, CatalogRoutes.SONG_PATTERN,
)

internal val PlaybackDockHorizontalPadding = 20.dp

/** The Mini has one stable dock; the queue remains anchored above it. */
internal const val MINI_PLAYER_QUEUE_ANCHOR_GAP_DP = 80

internal fun miniPlayerBottomPaddingTargetDp(): Int = 14

/** Keeps global player chrome hidden until the exiting full-screen player is no longer visible. */
internal fun shouldShowMiniPlayer(
    currentRoute: String?,
    visibleRoutes: List<String?>,
    playerRoute: String,
): Boolean = currentRoute != null &&
    currentRoute != playerRoute &&
    visibleRoutes.none { it == playerRoute }

/** A popped page stays visible until its exit finishes. Keep the same Full in its
 * destination underlay until then, rather than lifting it above that departing page.
 * Stack indices also cover the first pop frame before currentBackStack catches up. */
internal fun shouldKeepCurrentPlayerInNavigation(
    currentOwner: String,
    visibleOwners: List<String>,
    backStackOwners: List<String>,
): Boolean {
    val currentIndex = backStackOwners.indexOf(currentOwner)
    return visibleOwners.any { owner ->
        if (owner == currentOwner) false
        else backStackOwners.indexOf(owner).let { it < 0 || it > currentIndex }
    }
}

/** A retained full player is the backdrop for its immersive launch, never the Home bar. */
internal fun shouldRenderHomeBarDuringImmersive(immersiveVisible: Boolean, fromPlayer: Boolean, uncovered: Boolean): Boolean =
    !immersiveVisible || (!fromPlayer && uncovered)
