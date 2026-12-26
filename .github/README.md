<p align="center">
    <a href="https://keepandroidopen.org"><img src="keep-android-open.png" alt="Android is becoming a locked down platform starting in 2027. Click to learn more." width="800"></a>
</p>

<h1 align="center">Miracle Player</h1>

<p align="center">
  <img src="app-icon.png"  alt="Miracle Player Icon" width="150"><br>
  <b>A cozy, local music player for Android.</b><br>
  Miracle Player is a fork of <a href="https://github.com/OxygenCobalt/Auxio">Auxio</a>:
  all of Auxio's fast, simple playback, plus a few extras of its own.
</p>

<p align="center">
  <a href="#planned"><b>Planned features</b></a> ·
  <a href="#getting-it"><b>Getting it</b></a> ·
  <a href="#building"><b>Building</b></a>
</p>

## Screenshots

Coming soon.

## Status

Miracle Player is brand new and in early development. There's no release yet.
Currently, it only has its own name, app ID (`app.kururin.miracleplayer`) and icon. It
can be installed right next to Auxio.

<a name="planned"></a>

## Planned features

- ~~**Pause at zero volume (and resume when volume goes above 0%) option**~~ ✓
  - **No playing at 0% volume sub-option**
- **Custom playlist icons**
- **Folder browser with search**
- ~~**Optional black and white icon to fit GrapheneOS aesthetic**~~ ✓
- ~~**Option to rename app to "Music Player" on the home screen and app drawer.**~~ ✓
- **More home screen widgets**

<a name="getting-it"></a>

## Getting it

Not yet! When the first version is ready, you'll be able to get it from:

- GitHub Releases
- Third Party F-Droid Repo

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