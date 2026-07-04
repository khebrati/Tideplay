# Tideplay

**A calm, personal podcast player for Android, TV, and Wear OS.**

Tideplay is a Kotlin podcast app built with Jetpack Compose, Material 3, and a shared core for podcast data, domain logic, and media playback state.

## Screenshots

<p align="center">
  <img src="docs/screenshot-1.png" alt="Tideplay mobile screenshot 1" width="23%">
  <img src="docs/screenshot-2.png" alt="Tideplay mobile screenshot 2" width="23%">
  <img src="docs/screenshot-3.png" alt="Tideplay mobile screenshot 3" width="23%">
  <img src="docs/screenshot-4.png" alt="Tideplay mobile screenshot 4" width="23%">
</p>

## Goals

* Real podcast discovery from public RSS feeds
* Personal library, queue, and playback controls
* Adaptive layouts for phones, foldables, TV, and Wear OS
* Calm, accessible Material design
* Clear module boundaries for data, domain, design system, and app surfaces

## Tech

* Kotlin
* Jetpack Compose
* Material 3
* Room
* Hilt
* Media3
* Coil
* Horologist for Wear OS media UI

## Status

Work in progress.

Current focus: Tideplay branding, playback polish, feed reliability, and cross-device experience.

## Running Locally

```bash
git clone https://github.com/tideplay/tideplay.git
cd tideplay
./gradlew :mobile:installDebug
```

TV and Wear builds are available through the `:tv` and `:wear` Gradle modules.

## License

Apache License 2.0. See [LICENSE](https://www.apache.org/licenses/LICENSE-2.0).

Podcast audio, artwork, titles, and creator trademarks belong to their respective owners.
