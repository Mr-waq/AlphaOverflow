# Next Chat Prompt — Continue AlphaOverflow

You are continuing the AlphaOverflow Android project. Read this before doing anything.

## What AlphaOverflow is
A clean Android app for HSV color detection and overlay visualization.
Package: `com.alphaoverflow`. Min SDK 29, target SDK 34, compile SDK 35.

## Completed so far
Phase 1 is complete. A buildable Android foundation with Jetpack Compose dashboard exists.
Build is done via GitHub Actions (`.github/workflows/build-apk.yml`) using
Gradle 8.9 installed by `gradle/actions/setup-gradle@v4` (no Gradle wrapper).

## What exists
- Root Gradle files (`settings.gradle.kts`, `build.gradle.kts`, `gradle.properties`).
- `app/build.gradle.kts` with AGP 8.7.3, Kotlin 2.0.21, Compose BOM.
- `app/src/main/AndroidManifest.xml`, `themes.xml`, `MainActivity.kt` (UI with Start/Pause/Stop).
- GitHub Actions workflow that builds and uploads debug APK.

## Exact next phase
**Phase 2 — Native C++ engine and JNI foundation**
Scope:
- Add `app/src/main/cpp/` with `CMakeLists.txt` and a minimal C++ file.
- Add `NativeBridge.kt` and JNI init/cleanup in C++.
- Add a native self-test that returns a verifiable value.
- Configure `externalNativeBuild` in `app/build.gradle.kts`.
- Do NOT implement MediaProjection or screen capture yet.
Acceptance criteria:
- APK builds successfully with native code via GitHub Actions.
- Kotlin can call native init/release and self-test without crashing.
- Logs show the native self-test result.

## Forbidden actions
- Do not reuse `com.alpha.overlay` or AlphaOverlay branding.
- Do not skip Phase 2 and start MediaProjection.
- Do not claim builds passed without observing GitHub Actions results.
- Do not switch back to Gradle wrapper unless explicitly requested.

## User skill level
The user edits files through the GitHub web interface and tests APKs on a phone.
No Android Studio, no local SDK. Give exact file paths and complete file contents.
