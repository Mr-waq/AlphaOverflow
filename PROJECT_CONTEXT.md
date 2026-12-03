# AlphaOverflow — Project Context

## Product purpose
Android app for color detection and tracking. Captures screen, processes locally, visualizes via overlay.

## Identity
- App name: AlphaOverflow
- Package: `com.alphaoverflow`
- Min SDK 29, Target SDK 34, Compile SDK 35

## Technology stack
- AGP 8.7.3, Kotlin 2.0.21, Compose BOM, JDK 17
- GitHub Actions for building (no local Android Studio)

## Non-goals
- No cheating/anti-cheat bypass
- No arbitrary native code execution
- No dynamic plugin loading

## Known limitations
- Phase 1 only: buildable foundation. No capture or tracking yet.
