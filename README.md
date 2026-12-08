# 松果 SONG

> 原生 Android 实时液态玻璃多音源音乐播放器（Kotlin + Jetpack Compose + Material 3 + Backdrop + Media3）

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
[![Android](https://img.shields.io/badge/Android-8.0%2B%20(API%2026)-3DDC84.svg)](#安装与使用)
[![Version](https://img.shields.io/badge/Release-v1.0.23-FF6B4A.svg)](#版本与下载)

**松果 SONG** 是一款追求高帧率流畅度、液态玻璃视觉质感与本机隐私体验的原生 Android 音乐播放器。应用采用单一 Media3（ExoPlayer）播放链路与 Backdrop 实时液态玻璃材质，支持多音源浏览与账号登录、3D CD 每日推荐架、PCM 音频驱动的沉浸舞台、时光藏馆 10 周封面日历墙，以及基于 **MyGo 云音乐** 插件规范的开放插件管理。

---

## 核心特性

- **实时液态玻璃交互（Backdrop）**：底栏、悬浮迷你播放条、顶部操作圆钮与上下文菜单均采用真实实时折射玻璃材质，手势跟手、弹性回弹，并针对 120Hz 高刷屏与功耗进行按需离屏录制与零每帧分配优化。
- **四页精简导航 + 单账号切换圆钮**：底部「主页 / 音乐库 / 藏馆 / 设置」四页原生横向滑切，右侧独立账号圆钮一键切换浏览音源与管理账号，切换浏览音源不中断当前正在播放的歌曲与队列。
- **封面拼图波浪动效 & 大歌单丝滑滚动**：歌单与榜单页顶部采用真实封面拼接背景，缓存直出与首次加载统一展现柔和波浪入场；百首至千首大歌单高速滚动顺滑低发热。
- **每日推荐 3D CD 唱片架**：可左右拨动的 3D CD 唱片翻架与刻度尺交互，配合真实专辑封面渲染。
- **沉浸舞台（引用自 Mineradio）**：播放页内点击星月沉浸入口，即可进入由实时 PCM 音频驱动的 WebGL 粒子舞台与逐字原位点亮歌词。
- **时光藏馆（聆听墙与曲线）**：纯本机统计的 10 周连续真实封面日历墙、点日展开当周横向封面条、可切换「分钟 / 首数」的连续聆听曲线，所有记录完整留存在本地。
- **开放插件管理（引用 MyGo 云音乐规范）**：在「设置 → 插件管理」中可按需导入与管理兼容 MyGo 云音乐规范的第三方音源插件（本开源仓库与公开正式包**不内置**任何第三方平台插件）。
- **本机加密备份与恢复**：支持将个人聆听记录与配置加密导出为本地备份文件，换机或重装随时恢复。

---

## 使用说明

1. **切换音源与登录**：点击底栏最右侧的**账号圆钮**，可自由切换本地音乐或各支持平台的浏览视图并登录本人账号；切源时当前播放队列保持不变。
2. **浏览与播放**：
   - 在**主页**可快速进入搜索、每日推荐（3D CD 唱片架）、私人雷达与推荐歌单；
   - 在**音乐库**可查看本地歌曲、收藏歌曲与个人歌单，点击歌曲右侧「…」可呼出实时液态玻璃菜单；
   - 在**藏馆**可横向拖动 10 周封面墙，点击任意日期展开当周歌曲聚合与下方聆听曲线（支持 45 秒短听过滤）。
3. **进入沉浸舞台**：点击迷你播放条展开播放页，点击星月沉浸卡片即可进入粒子与逐字歌词沉浸舞台；支持跟手下拉或返回无缝退回。
4. **插件管理**：前往「**设置 → 插件管理**」，按 MyGo 云音乐插件格式自行导入所需插件包（`.zip` / 插件目录），启用后即可在音源切换面板中使用。
5. **数据安全与备份**：前往「**设置 → 备份与恢复**」可随时生成加密本地备份。

---

## 版本与下载

- **当前公开正式版**：`v1.0.23`（`versionCode = 24`，`minSdk = 26 / Android 8.0+`）
- **下载方式**：前往本仓库 [Releases](../../releases) 页面下载官方签名安装包 `SONG-v1.0.23.apk`。
- **安全与透明度**：公开正式包采用 R8 代码混淆与资源压缩并由正式证书签名，**不加第三方商业壳**、**不包含任何私有账号/凭据文件**、**不预装第三方插件**，且不含任何广告或远程统计 SDK。

---

## 本地构建

本仓库为标准 Android Gradle 工程，无需任何私有配置或密钥即可直接编译 Debug 包：

```bash
# 1. 配置本地 Android SDK 路径（或直接在 Android Studio 中打开自动生成）
#    在仓库根目录创建 local.properties，写入：sdk.dir=/path/to/Android/Sdk

# 2. 运行单元测试
./gradlew :app:testBenchmarkUnitTest

# 3. 编译 Debug 安装包
./gradlew :app:assembleDebug
```

### 发布签名（可选）

若需自行构建 Release 正式签名包，请在本地创建 `.private/signing/keystore.properties`（已被 `.gitignore` 忽略，请勿提交）：

```properties
storeFile=your-release.keystore
storePassword=YOUR_STORE_PASSWORD
keyAlias=YOUR_KEY_ALIAS
keyPassword=YOUR_KEY_PASSWORD
```

然后执行：

```bash
./gradlew :app:assembleRelease
```

---

## 引用与致谢

本项目在开发过程中参考并使用了以下优秀开源项目与社区规范，特此郑重致谢（完整许可证与上游声明详见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)）：

- **沉浸页视觉与粒子舞台**：引用并深度适配自 **[Mineradio](https://github.com/XxHuberrr/Mineradio)**（GPL-3.0-only）的 `Emily` 沉浸舞台视觉预设、粒子渲染、节拍分析、逐字歌词与镜头系统思路，并保留了上游完整的 `UPSTREAM-NOTICE.md`、`SONG-ADAPTATION-NOTICE.md` 及许可证文件（见 `app/src/main/assets/emily/licenses/`）。
- **插件管理体系**：引用并兼容 **MyGo 云音乐** 插件规范与运行时接口设计，由松果 SONG 提供独立的 Android 宿主管理与运行时桥接实现。为尊重各平台协议与上游许可边界，本公开仓库与公开正式安装包不捆绑任何第三方平台插件。
- **实时液态玻璃**：基于 [Kyant0/Backdrop](https://github.com/Kyant0/AndroidLiquidGlass) 与 `Shapes`（Apache-2.0）。
- **核心基础库**：AndroidX Media3 (ExoPlayer)、Jetpack Compose、Coil 3、OkHttp、Retrofit、Room、Hilt、DataStore、Three.js (MIT)、music-tempo (MIT)、ZXing、OpenCC4J 等。

---

## 免责声明与合规说明

1. **非官方客户端**：松果 SONG 为个人学习与技术交流性质的开源客户端，**不是**网易云音乐、QQ 音乐、酷狗音乐、汽水音乐、Spotify 或任何音乐平台的官方应用，亦不隶属于上述任何公司或机构。
2. **尊重版权与平台权益**：本项目不提供、不内置任何破解付费、绕过 VIP 限制或盗版音频下载功能；所有歌曲播放、收藏、歌单与歌词均严格依赖用户本人的合法账号权益或用户自有本地音频文件。请在使用过程中自觉遵守相关音乐平台的服务条款及所在地法律法规。
3. **纯本机数据**：用户的账号会话、听歌记录、收藏与设置均仅保存在用户自己的设备本地，本项目不搭建任何收集用户数据的远程服务器。
4. **插件免责**：用户通过插件管理自行导入的第三方插件，其合法性与版权责任由插件作者及使用者自行承担。

---

## 开源协议

本项目基于 **[GNU General Public License v3.0 (GPL-3.0)](LICENSE)** 开源发布。

这意味着你可以自由学习、修改和分发本项目源码，但**任何基于本项目的修改、二次封装（含换皮、打包分发）均必须遵守 GPL-3.0 协议**：
- 必须同样以 **GPL-3.0** 协议完整公开修改后的源代码；
- 必须保留原始版权声明、许可证全文及 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) 中的全部第三方归属声明；
- **禁止**在未遵守 GPL-3.0 开源义务的前提下将本项目或改皮衍生品闭源商业化或付费售卖。
