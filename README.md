# Rairin Recorder Rebuilt

Clean-source reconstruction of the Rairin Recorder Android application, based on analysis of the user-provided APK.

## Project status

This repository is at the initial documentation stage. No application source implementation or successful Android build is claimed yet.

## Build targets

- Minimum Android: API 26 (Android 8.0)
- Compile SDK: 36
- Target SDK: 36
- Language: Kotlin
- Build system: Gradle Kotlin DSL
- CI runtime: JDK 17 with GitHub Actions

## Architecture direction

- Single Android application module: `:app`
- Android View System with ViewBinding and Material 3
- Platform capture stack: MediaProjection, MediaCodec, AudioRecord, and MediaMuxer
- A foreground `RecorderService` owns each capture session and its resources
- Activities, the optional floating overlay, and the Quick Settings tile communicate with the service through commands
- MediaStore is the primary destination for recordings

## Compatibility constraints

- API 26–28: microphone and mute modes; internal playback capture is unavailable
- API 29+: internal playback capture where Android audio-capture policy permits it
- API 33+: runtime notification permission handling
- API 34+: MediaProjection foreground-service requirements, callback registration, and per-session consent handling
- API 26–36 behavior must be validated in CI and on devices; compatibility is not yet verified

## Privacy

The application is intended to work locally without analytics, advertising, telemetry, trackers, or background data collection.

## Engineering rules

- Preserve the original APK; this repository contains a separate implementation.
- Use package ID `rairin.recorder.rebuilt` to allow side-by-side installation with the original app.
- Do not claim runtime behavior or build success without test evidence.
- Implement capture lifecycle, error handling, encoder draining, and resource cleanup explicitly.
