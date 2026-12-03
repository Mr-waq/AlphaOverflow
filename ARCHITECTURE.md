# AlphaOverflow — Architecture (Initial Draft)

## Module boundaries
- `app/` — Android module
- `app/src/main/java/com/alphaoverflow/` — Kotlin (UI, core, services, nativebridge)
- `app/src/main/cpp/` — C++ (engine, algorithms, processing, jni) — *to be added in Phase 2*

## Data flow (target)
1. MediaProjection captures screen → ImageReader.
2. Frame buffer passed via JNI to C++.
3. C++ applies HSV threshold, detects regions, returns bounding boxes.
4. Kotlin renders results in overlay.

## JNI contract (to be defined in Phase 2)
- `nativeInit(width, height)`
- `nativeProcessFrame(buffer, stride, ...)`
- `nativeRelease()`

## Threading
- Capture and native processing on worker threads.
- UI updates on main thread.
- Bounded frame queue with drop-oldest policy.
