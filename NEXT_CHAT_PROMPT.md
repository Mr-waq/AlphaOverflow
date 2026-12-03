# Next Chat Prompt — Continue AlphaOverflow

You are continuing the AlphaOverflow Android project. Read this before doing anything.

## What AlphaOverflow is
A clean Android app for HSV color detection and overlay visualization.
Package: `com.alphaoverflow`. Min SDK 29, target SDK 34.

## Completed so far
Phase 0: identity confirmed, technology stack chosen, handoff documents created.
No Android project code exists yet.

## What exists
Only documentation files (PROJECT_CONTEXT.md, PROGRESS.md, ARCHITECTURE.md, CHANGELOG.md,
and this file). No Gradle files, no Kotlin, no C++.

## Exact next phase
**Phase 1 — Buildable Android foundation**
Scope:
- Create the Android project with the agreed package name.
- Configure Kotlin, Compose, Gradle, NDK, and CMake.
- Build a minimal dashboard that launches.
- Do NOT add MediaProjection, tracking, or overlay yet.
Acceptance criteria:
- `./gradlew assembleDebug` succeeds.
- APK installs and dashboard renders.

## Forbidden actions
- Do not reuse `com.alpha.overlay` or AlphaOverlay branding.
- Do not skip Phase 1 and start screen capture.
- Do not invent repository URLs or claim builds passed without verification.

## User skill level
The user is not an experienced Android developer. Give exact file paths, complete
file contents, and one command at a time.