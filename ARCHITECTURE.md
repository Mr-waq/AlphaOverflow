# AlphaOverflow — Architecture (Initial Draft)

## Module boundaries
- `app/` — Android application module
- `app/src/main/java/com/alphaoverflow/` — Kotlin source
  - `ui/dashboard`, `ui/settings`, `ui/components`
  - `core/` — TrackingManager, CaptureManager, ConfigManager, OverlayManager
  - `services/` — CaptureService, OverlayService
  - `nativebridge/` — NativeBridge.kt
- `app/src/main/cpp/` — C++ source
  - `engine/`, `algorithms/`, `processing/`, `jni/`

## Data flow (high level)
1. MediaProjection captures screen → ImageReader.
2. Frame buffer passed via JNI to C++.
3. C++ applies HSV threshold, detects regions, returns bounding boxes/centers.
4. Kotlin receives results and renders them in the overlay.

## JNI contract (to be defined in Phase 2)
- `nativeInit(width, height)`
- `nativeProcessFrame(buffer, stride, ...)`
- `nativeUpdateConfig(json)`
- `nativePause()`, `nativeResume()`
- `nativeRelease()`

## Threading rules
- Capture on a dedicated worker thread.
- Native processing on a separate worker thread.
- UI updates only on the main thread.
- Bounded frame queue with drop-oldest policy.

## Configuration
- Versioned JSON (`schema_version: 1`).
- Stored via DataStore.
- Validated before applying to the native engine.