package com.songguomusic.app.data.remote

/** Single source of truth for platform base endpoints (values unchanged from the previous magic strings). */
internal object PlatformEndpoints {
    const val NeteaseBase = "https://music.163.com/"
    const val NeteaseEapi = "https://interface.music.163.com/eapi/"
    const val NeteaseWeapi = "https://music.163.com/weapi/"
    const val NeteaseXeapiPlayback = "https://interface3.music.163.com/xeapi/song/enhance/player/url/v1"
    const val NeteasePublicKey = "https://interface.music.163.com/api/gorilla/anti/crawler/security/key/get"

    const val QqMusicu = "https://u.y.qq.com/cgi-bin/musicu.fcg"
    val QqMusicuCandidates: List<String> = listOf(
        QqMusicu,
        "https://szu.y.qq.com/cgi-bin/musicu.fcg",
        "https://shu.y.qq.com/cgi-bin/musicu.fcg",
    )

    const val KugouV5Url = "https://gateway.kugou.com/v5/url"
    const val KugouPrivUrl = "https://tracker.kugou.com/v6/priv_url"
    const val KugouLegacyPlayInfo = "https://m.kugou.com/app/i/getSongInfo.php?cmd=playInfo"
}

/** Web/H5 profile of Kugou; the account (native) profile stays in [KugouClientEdition]. */
internal object KugouWebProfile {
    const val WebAppId = "1014"
    const val H5SrcAppId = "2919"
    const val H5ClientVer = "20000"
    const val H5Sign = "NVPh5oo715z5DIWAeQlhMDsWXXQV4hwt"

    /** Same salt as [KugouClientEdition.STANDARD] playbackKeySalt; referenced here to avoid a second copy. */
    val SignKeySalt: String = KugouClientEdition.STANDARD.playbackKeySalt
}
