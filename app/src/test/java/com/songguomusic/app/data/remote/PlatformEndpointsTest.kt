package com.songguomusic.app.data.remote

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Regression guard for the endpoint/profile convergence (values must stay byte-identical). */
class PlatformEndpointsTest {
    @Test
    fun neteaseEndpointsKeepOriginalValues() {
        assertEquals("https://music.163.com/", PlatformEndpoints.NeteaseBase)
        assertEquals("https://interface.music.163.com/eapi/", PlatformEndpoints.NeteaseEapi)
        assertEquals("https://music.163.com/weapi/", PlatformEndpoints.NeteaseWeapi)
        assertEquals(
            "https://interface3.music.163.com/xeapi/song/enhance/player/url/v1",
            PlatformEndpoints.NeteaseXeapiPlayback,
        )
        assertEquals(
            "https://interface.music.163.com/api/gorilla/anti/crawler/security/key/get",
            PlatformEndpoints.NeteasePublicKey,
        )
    }

    @Test
    fun qqMusicuPrimaryAndCandidates() {
        assertEquals("https://u.y.qq.com/cgi-bin/musicu.fcg", PlatformEndpoints.QqMusicu)
        assertEquals(
            listOf(
                "https://u.y.qq.com/cgi-bin/musicu.fcg",
                "https://szu.y.qq.com/cgi-bin/musicu.fcg",
                "https://shu.y.qq.com/cgi-bin/musicu.fcg",
            ),
            PlatformEndpoints.QqMusicuCandidates,
        )
    }

    @Test
    fun kugouPlaybackEndpointsKeepOriginalValues() {
        assertEquals("https://gateway.kugou.com/v5/url", PlatformEndpoints.KugouV5Url)
        assertEquals("https://tracker.kugou.com/v6/priv_url", PlatformEndpoints.KugouPrivUrl)
        assertEquals(
            "https://m.kugou.com/app/i/getSongInfo.php?cmd=playInfo",
            PlatformEndpoints.KugouLegacyPlayInfo,
        )
    }

    @Test
    fun kugouWebProfileSignSaltMatchesStandardEdition() {
        assertEquals("1014", KugouWebProfile.WebAppId)
        assertEquals("2919", KugouWebProfile.H5SrcAppId)
        assertEquals("20000", KugouWebProfile.H5ClientVer)
        assertEquals("NVPh5oo715z5DIWAeQlhMDsWXXQV4hwt", KugouWebProfile.H5Sign)
        assertEquals(
            KugouClientEdition.STANDARD.playbackKeySalt,
            KugouWebProfile.SignKeySalt,
        )
        assertTrue(KugouWebProfile.SignKeySalt.isNotBlank())
    }
}
