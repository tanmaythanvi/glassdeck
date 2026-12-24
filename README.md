# Glassdeck

Glassdeck is a music player for Android that plays the files on your device. It never goes online: the app doesn't even ask for the internet permission.

![The song list, the albums, the player and the equalizer](docs/screens.jpg)

## What it does

- Finds the songs and videos on your device and sorts them by album, artist and folder. The list is kept, so the next start is fast.
- Prepares the next song while the current one is still playing, so there is no gap between them.
- Has playlists, a list of what you played last, a search and three ways to sort.
- Has a five-band equalizer with the presets Flat, Bass Boost and Vocal.
- Changes the playback speed, and stops after a time you set.
- Shows its controls in a notification and on the lock screen.
- Draws the sound as waves while it plays.
- Has a dark and a light theme with surfaces that look like glass.

## Install

Android 7.0 or newer is needed. There is no download yet, so build it yourself:

```bash
git clone https://github.com/tanmaythanvi/glassdeck.git
cd glassdeck
./gradlew assembleDebug
```

This needs JDK 17 and the Android SDK. The app is then in `app/build/outputs/apk/debug/app-debug.apk`. With a phone connected over USB, `./gradlew installDebug` puts it there directly. In Android Studio, open the folder and press Run.

## Permissions

| Permission | Why |
| --- | --- |
| Music and audio, photos and videos | To find and play your files |
| Notifications | For the playback controls |
| Microphone | Android counts reading the sound that is playing as recording. The app uses it only to draw the waves. Without it, everything else works |

## How it is built

The app is written in Kotlin with Jetpack Compose.

- `data/`: finds the files, keeps them in a Room database and makes the small cover pictures
- `playback/`: plays the queue with two `MediaPlayer`s, runs the notification and the equalizer
- `ui/`: the view model, the playback controls and the theme
- `MainActivity.kt`: the screens

## Tests

```bash
./gradlew testDebugUnitTest
```
