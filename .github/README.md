> [!CAUTION]
> Google will turn Android into a locked-down platform, restricting your essential freedom to install apps of your choice. Make your voice heard – [**Keep Android Open**](https://keepandroidopen.org/).


<h1 align="center">Miracle Player</h1>

<p align="center">
  <img src="app-icon.png"  alt="Miracle Player Icon" width="150"><br>
  <b>A cozy, local music player for Android.</b>
</p>

<p align="center">
  <a href="#about"><b>About</b></a> ·
  <a href="#features"><b>Features</b></a> ·
  <a href="#installation"><b>Installation</b></a> ·
  <a href="#building"><b>Building</b></a> ·
  <a href="#credits"><b>Credits</b></a>
</p>

<a name="about"></a>

## 🎶 About

Miracle Player is a music player, based on Auxio, with a couple of added features. I decided to fork Auxio due to it simply just being a music player with nothing much added on top.

## 🖼️ Screenshots

Coming soon.

<a name="features"></a>

## 🐱 Features

- Pause at zero volume (and resume when volume goes above 0%) option
  - No playing at 0% volume sub-option
- Optional black and white icon to fit GrapheneOS aesthetic
- Option to rename app to "Music Player"

<a name="planned"></a>

### Planned Features

- Custom playlist icons
- Folder browser with search
- More home screen widgets
- Automatic wallpaper changing depending on which song, album, or playlist is currently playing
- Listening stats
- Bit-perfect USB-DAC support

<a name="installation"></a>

## 📲 Installation

<a href="https://github.com/kururin625/Miracle-Player/releases"><img src="https://raw.githubusercontent.com/machiav3lli/oandbackupx/034b226cea5c1b30eb4f6a6f313e4dadcbb0ece4/badge_github.png" alt="Get it on GitHub" height="80"></a> <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/kururin625/Miracle-Player"><img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="80"></a><br>
<details>
  <summary>For Obtainium users</summary>
  
> When adding it to Obtainium, **turn on "Include prereleases"**. Miracle Player is still in pre-release, and Obtainium will skip it otherwise. You can turn it off once stable releases are available.
  
</details>
<details>
  <summary>APK verification</summary>
  
> To verify you have the correct installation of Miracle Player, use an app like AppVerifier (or a trusted fork like AppVerifier BG) to compare the SHA-256 signing key hash with the .txt file in the releases. You can also get the hash from my [Mastodon](https://mastodon.social/@kururin/117852353138403610).

</details>


There are no plans to release Miracle Player on the Google Play Store.

<a name="building"></a>

## 🛠️ Building

Miracle Player relies on a patched version of Media3 that enables some extra playback features, alongside taglib for metadata
parsing. This adds some caveats to the build process:
1. `cmake` and `ninja-build` must be installed before building the project.
2. The project uses submodules, so when cloning initially, use `git clone --recurse-submodules` to properly
download the external code.
3. You are **unable** to build this project on windows, as the custom Media3 build runs shell scripts that
will only work on unix-based systems.

### Set up Android Studio

#### Install Android Studio.

```bash
pkg -S android-studio
```

#### Configuring Android Studio:

- Be sure to have NDK tools, version 28.2.13676358. You can search it on Languages & Frameworks > Android SDK.
- Install Java-21 with your system package manager

    ```bash
    sudo pkg -S jdk21-openjdk
    ```
    Additionally: Set java version to jdk21-openjdk

- Run ./gradlew assembleDebug

#### Connecting to your Android Device

You can connect your Mobile Phone through USB to run the app. 

1. **Enable Developer Options on your phone**
   - Go to **Settings > About phone**  
   - Tap **Build number** 7 times until you see *"You are now a developer!"*

2. **Enable USB debugging**
   - Go to **Settings > Developer options**  
   - Turn on **USB debugging**

3. **Connect your phone to the computer**
   - Use a USB cable  
   - On your phone, accept the *Allow USB debugging?* prompt

4. **Verify that your device is detected**
   ```bash
   cd ~/Android/Sdk/platform-tools
   ./adb devices
   ```

Android Studio also offers virtual devices that come with this pre-configured.

#### Install the app on the Android Phone
To install the app on your physical device or emulator, run this command:

```bash
./gradlew installDebug
```

Miracle Player should now appear in the list of Apps

#### Load music to Miracle Player (Optional)

You can move files from your pc to your device / emulator to test the music using this command:

```bash
cd ~/Android/Sdk/platform-tools
./adb push ~Music/ /sdcard/Music
```


<a name="credits"></a>

## 📜 Credits and license

- Based on [Auxio](https://github.com/OxygenCobalt/Auxio) by Alexander
  Capehart (OxygenCobalt) and its contributors. Miracle Player is an
  independent fork and isn't affiliated with or endorsed by Auxio.

License: GPL-3.0 (see [`LICENSE`](../LICENSE)).

## 💛 Donations

Before you donate, you should be aware **I am heavily using AI to develop this app**. It is not a vibe-coded project. Rest assured, I manually write and check every line of code I add and remove.

If you're fine with that and enjoy using Miracle Player, then do please consider donating!

Monero (XMR):
```
8BeLSvuyjbDF4jJxu1zNj62JBW1RBjk3f5QzvkbQyjrafqepdXiN4qxXbUtnZKnK93EdTqYefKwd6JwRV9nMyKi2CAWbJuE
```
