> [!CAUTION]
> Google will turn Android into a locked-down platform, restricting your essential freedom to install apps of your choice. Make your voice heard – [**Keep Android Open**](https://keepandroidopen.org/).


<h1 align="center">Miracle Player</h1>

<p align="center">
  <img src="app-icon.png"  alt="Miracle Player Icon" width="150"><br>
  <b>A cozy, local music player for Android.</b><br>
  Miracle Player is a fork of <a href="https://github.com/OxygenCobalt/Auxio">Auxio</a>:
  all of Auxio's fast, simple playback, plus a few extras of its own.
</p>

<p align="center">
  <a href="#features"><b>Features</b></a> ·
  <a href="#getting-it"><b>Getting it</b></a> ·
  <a href="#building"><b>Building</b></a> ·
  <a href="#credits"><b>Credits</b></a>
</p>

<a name="features"></a>

## Features

- Pause at zero volume (and resume when volume goes above 0%) option
  - No playing at 0% volume sub-option
- Optional black and white icon to fit GrapheneOS aesthetic
- Option to rename app to "Music Player"

<a name="planned"></a>

### Planned Features

- Custom playlist icons
- Folder browser with search
- More home screen widgets

<a name="getting-it"></a>

## Getting it

<a href="https://github.com/kururin625/Miracle-Player/releases"><img src="https://raw.githubusercontent.com/machiav3lli/oandbackupx/034b226cea5c1b30eb4f6a6f313e4dadcbb0ece4/badge_github.png" alt="Get it on GitHub" height="80"></a> <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/kururin625/Miracle-Player"><img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="80"></a><br>
When adding it to Obtainium, **turn on "Include prereleases"**. Miracle Player is still in pre-release, and Obtainium will skip it otherwise. You can turn it off once stable releases are available.


There are no plans to release Miracle Player on the Google Play Store.

<a name="building"></a>

## Building

You need Linux or macOS (Auxio's media library is built with shell scripts),
Android Studio, and `cmake`, `ninja` and `make` from your package manager.

1. Clone with the submodules:
   `git clone --recurse-submodules https://github.com/kururin625/Miracle-Player.git`
2. In Android Studio's SDK Manager, install **NDK 28.2.13676358** and
   **CMake 3.22.1**.
3. Open the project once so Android Studio writes `local.properties`, then
   copy it into the `media` folder: `cp local.properties media/`
4. Build TagLib once before the first sync:
   `./gradlew :musikr:assembleTaglib`
5. Sync, then Run.

<a name="credits"></a>

## Credits and license

- Based on [Auxio](https://github.com/OxygenCobalt/Auxio) by Alexander
  Capehart (OxygenCobalt) and its contributors. Miracle Player is an
  independent fork and isn't affiliated with or endorsed by the Auxio project.

License: GPL-3.0, like Auxio (see [`LICENSE`](../LICENSE)).

## Donations

If you enjoy using Miracle Player, please consider donating!

Monero (XMR):
```
8BeLSvuyjbDF4jJxu1zNj62JBW1RBjk3f5QzvkbQyjrafqepdXiN4qxXbUtnZKnK93EdTqYefKwd6JwRV9nMyKi2CAWbJuE
```