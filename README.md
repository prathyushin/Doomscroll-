<div align="center">

<img src="docs/logo.png" alt="Doom Scroll Logo" width="92" height="92" />

# Doom Scroll

**Keep Instagram DMs, Stories, and Search. Cut out the Reels rabbit hole.**

[![Latest Release](https://img.shields.io/badge/release-v2.1.4%20Zen-B8F2D0?style=flat-square&labelColor=101114)](https://github.com/prathyushin/Doomscroll-/releases/tag/v2.1.4)
[![Platform](https://img.shields.io/badge/Android-8.0%2B-1B1A1F?style=flat-square&labelColor=101114)](https://github.com/prathyushin/Doomscroll-/releases/download/v2.1.4/DoomScroll-v2.1.4.apk)
[![License](https://img.shields.io/badge/license-MIT-1B1A1F?style=flat-square&labelColor=101114)](LICENSE)
[![Privacy](https://img.shields.io/badge/tracking-zero-B8F2D0?style=flat-square&labelColor=101114)](#privacy--safety)

<a href="https://github.com/prathyushin/Doomscroll-/releases"><img src="https://img.shields.io/github/downloads/prathyushin/Doomscroll-/total?style=flat-square&label=downloads&color=a7f3d0&labelColor=18181b" alt="Downloads"></a>


<br/>

### [⬇ Download DoomScroll-v2.1.4.apk (Android)](https://github.com/prathyushin/Doomscroll-/releases/download/v2.1.4/DoomScroll-v2.1.4.apk)

*Free • Open Source • No Account Needed • No Ads*

[Release Notes](https://github.com/prathyushin/Doomscroll-/releases/tag/v2.1.4) · [All Releases](https://github.com/prathyushin/Doomscroll-/releases) · [Report a Bug](https://github.com/prathyushin/Doomscroll-/issues) · [Our Studio Website](https://prathyushin.github.io)

</div>

---


## Screenshots

<div align="center">

<p><b>1. Instagram without Reels + Tucked Dock Handle</b></p>
<img src="docs/screenshots/ig_hidden_dock.jpg" width="280" alt="Instagram without Reels and tucked dock handle" />

<br/><br/>

<p><b>2. Auto-Hiding 3-Second Liquid-Glass Dock</b></p>
<img src="docs/screenshots/ig_glass_dock.jpg" width="280" alt="Auto-hiding liquid-glass dock" />

<br/><br/>

<p><b>3. Session Limits &amp; Gentle Pause Controls</b></p>
<img src="docs/screenshots/dashboard.jpg" width="280" alt="Doom Scroll Dashboard" />

<br/><br/>

<p><b>4. Smart Focus, Local Story Controls &amp; Privacy</b></p>
<img src="docs/screenshots/controls.jpg" width="280" alt="Focus Schedule, Story Controls, Privacy &amp; About" />

</div>

## Why Doom Scroll?

Deleting Instagram completely isn't realistic when friends still message you on DMs, share Stories, and tag you in posts. The real trap is opening the app to reply to one message and losing an hour to endless Reels.

**Doom Scroll** is a lightweight Android app that opens straight into Instagram while quietly removing the addictive parts so you stay connected without getting pulled into endless scrolling.

## What stays vs. what's blocked

| Kept (the useful parts) | Blocked or controlled |
| :--- | :--- |
| **Direct Messages** (chat, voice notes, photos) | **Reels feed tab** removed |
| **Stories** (plus local Story muting) | **Endless next-Reel swiping** blocked |
| **Search** (find people, accounts & topics) | **Mindless Explore grid** hidden before search |
| **DM & Search Reels** (watch the single video you opened) | **Suggested / recommended feed clutter** suppressed |
| **Profiles, posts, likes & comments** | **Long sessions** get a calm, optional pause |

## Highlights in `v2.1.4` (Zen)

- **Opens straight into Instagram:** Zero friction, no setup walls, and no guilt-tripping "why are you opening this app?" popups.
- **Auto-hiding liquid-glass dock:** A minimal translucent handle sits quietly at the bottom edge. Tap it to open Settings, and it hides again after 3 seconds.
- **Focus schedules:** Set workday or overnight wind-down hours (with full midnight wrap-around support) for stricter Reels blocking and shorter limits.
- **Gentle session pauses:** Set your own comfortable session limit and cooldown. Doom Scroll nudges you calmly instead of locking you out.
- **Local Story controls:** Long-press any Story tile (or add a username in Story Controls) to mute it locally inside Doom Scroll without touching your Instagram account settings.

## How to install on Android (30 seconds)

1. Tap **[Download DoomScroll-v2.1.4.apk](https://github.com/prathyushin/Doomscroll-/releases/download/v2.1.4/DoomScroll-v2.1.4.apk)** above.
2. Open the downloaded `.apk` file from your notifications or Files app.
3. If Android asks, allow **"Install unknown apps"** for your browser or file manager, then tap **Install**.
4. Open **Doom Scroll** and sign in on Instagram's official login page.

> **Play Protect friendly:** Direct-install builds intentionally avoid Accessibility and Notification Listener permissions, so Google Play Protect installs the APK cleanly without blocking your device.

## Privacy & safety

We know logging into Instagram inside a third-party app requires trust. Here's exactly how Doom Scroll works:

- **100% on-device:** No Doom Scroll account, no backend servers, no analytics, and no ads.
- **Official Instagram login:** You sign in directly on Instagram's official mobile website inside Android's WebView. Doom Scroll never reads or stores your password or DMs.
- **Just-in-time permissions:** Camera and microphone are only requested by Android if you tap to take a photo or record a voice note.
- **Open source (MIT):** Every line of code is public in this repository so anyone can inspect or build it themselves.
- **One-tap reset:** View your local usage footprint and wipe local data anytime in the built-in **Privacy Dashboard**.

## Build from source

Requires **JDK 17**, **Android SDK 35**, and **Gradle 8.7**:

```bash
git clone https://github.com/prathyushin/Doomscroll-.git
cd Doomscroll-
gradle testDebugUnitTest assembleDebug
```

The compiled APK is output to `app/build/outputs/apk/debug/app-debug.apk`.

## Copyright, attribution & brand notice

**© 2026 Pranav and Prathyush.** Licensed under the [MIT License](LICENSE) (see [NOTICE](NOTICE)).

- **Free to use, share, and clone:** Anyone can use, share, or build on Doom Scroll at no cost, **as long as you keep the copyright notice and clearly credit Pranav and Prathyush** in your app, repository, or redistribution.
- **Name & logo:** The name **Doom Scroll™** and its emblem belong to Pranav and Prathyush. If you publish a modified fork, please use a different name and icon so users aren't confused with official releases.

## Feedback & community

Trying Doom Scroll from X or a group chat? If you hit a bug, have a feature idea, or want to tell us what device you're testing on, [open an issue here](https://github.com/prathyushin/Doomscroll-/issues), we read everything.

---

<div align="center">

Built by **Pranav** and **Prathyush** · Licensed under [MIT](LICENSE)

*Doom Scroll is an independent project and is not affiliated with or endorsed by Meta or Instagram.*
## Disclaimer & terms

- **Independent project:** Doom Scroll is an independent open-source WebView shell and is not affiliated with, endorsed by, or sponsored by Meta or Instagram.
- **Official web login:** Sign-in happens directly on Instagram's official website inside Android's WebView. Doom Scroll does not use private APIs, scrape data, or store passwords or DMs.
- **Use at your own discretion:** Meta controls Instagram's web interface, features, and account policies. Software is provided "as is" under the [MIT License](LICENSE) without warranty.

</div>
