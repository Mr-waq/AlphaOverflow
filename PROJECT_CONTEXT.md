# AlphaOverflow — Project Context

## Product purpose
AlphaOverflow is an Android application for color detection and color tracking.
It captures the device screen, processes frames locally, and visualizes detected
colors as an overlay. Intended for educational CV experiments, offline games,
and testing alongside remote-play apps such as Chiaki.

## Scope and non-goals
- **In scope:** HSV color detection, bounding boxes, center points, overlay visualization,
  configurable thresholds, performance metrics, split-screen support.
- **Out of scope:** online-game cheating, anti-cheat bypass, input injection,
  arbitrary native code execution, dynamic plugin loading.

## Identity
- **App name:** AlphaOverflow
- **Package name / applicationId:** `com.alphaoverflow` (to be confirmed)
- **Min SDK:** 29 (Android 10)
- **Target SDK:** 34
- **Compile SDK:** 35

## Confirmed technology choices
| Component | Version |
|---|---|
| AGP | 8.7.3 |
| Kotlin | 2.0.21 |
| NDK | 27.0.12077973 |
| CMake | 3.22.1 |
| JDK | 17 |
| UI | Jetpack Compose |
| Native | C++ with JNI |
| Config | JSON + DataStore |

## Architecture summary
- Kotlin handles lifecycle, permissions, MediaProjection, overlay, and UI.
- C++ handles HSV thresholding, mask generation, contour detection, and tracking results.
- Communication via a small, documented JNI bridge.

## Important decisions
- New clean project; AlphaOverlay is reference only.
- Phased development with handoff files after every phase.
- No dynamic native plugin loader in v1.

## Known limitations (initial)
- Not yet built or tested on any device.
- MediaProjection and overlay behavior on Android 14+ needs verification in later phases.
