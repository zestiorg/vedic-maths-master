# Vedic Maths Master

Native Android application (**Kotlin + Jetpack Compose + Material 3**) for learning and practicing the 16 classical Vedic Maths sutras — 100% offline-first, targeting **Android 16 (API 36)**.

## Features
- **Home Dashboard:** XP, levels, daily streak tracking, Sutra of the Day, and quick launch tiles.
- **16 Classical Sutras Library:** Sanskrit (Devanagari) names, transliterations, English meanings, category filters, bookmarks, mastery tracking, and worked step-by-step examples.
- **Practice Arena:** 9 skill drills (*Squares Ending in 5*, *× 11*, *Nikhilam Near 100*, *× 99*, *Last Digits Sum to 10*, *Near 100 Squares*, *2×2 Crosswise*, *Subtract from 1000*, and *Mixed Mastery*) in both **Classic 10** and **60s Speed Blitz** modes with a custom numeric keypad and instant Vedic step hints.
- **Vedic Step Lab:** Enter your own numbers across 10 interactive solvers to watch each mental shortcut unfold step by step.
- **Stats & Settings:** Accuracy bars per skill, Light / Dark / System theme selector, and local-only progress storage.

## Tech Stack
- Kotlin `2.1.21` + Compose Compiler Plugin
- Jetpack Compose BOM `2025.05.01` & Material 3
- Navigation Compose `2.8.9`
- Android Gradle Plugin `8.9.1` / Gradle `8.11.1`
- `compileSdk = 36`, `targetSdk = 36`, `minSdk = 26`

## Downloading the APK on Android
Every push to `main` automatically runs unit tests, compiles the APK via **GitHub Actions**, and publishes a direct-download `.apk` under **Releases → `latest-debug`** for one-tap installation on your phone (no computer required).
