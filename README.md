# SmartIsland Pixel

Pixel-focused SystemUI Dynamic Island experiment based on the GPL-3.0 SmartIsland project.

## Target device
- Google Pixel 9 Pro
- Android 17 build: CP4A.261205.008.B2
- Kernel reported by device: 6.1.172-android14-11
- Hook framework: Vector Active 2.2 (API 102)

## Stability-first plan
1. **Framework probe** — verify module loading in `com.android.systemui` without changing SystemUI.
2. **Compatibility probe** — identify safe Pixel SystemUI attachment points on the exact build.
3. **Island host** — add a minimal lifecycle-safe SystemUI view with cleanup.
4. **Core events** — notifications, media, charging and calls.
5. **Hardening** — crash recovery, diagnostics, battery and memory checks.

## Current status
This is an experimental source project, **not a finished or tested APK**. The initial framework probe does not render an island yet. Do not enable unverified SystemUI hooks on your daily-use device. Keep a recovery path available.

## Permission policy
The goal is to avoid Shizuku, AccessibilityService and `SYSTEM_ALERT_WINDOW` for island rendering. Notification content and call information may still require separately granted access unless reliable SystemUI-side event sources are implemented. Permissions will not be removed until replacement functionality is verified.

## Build
Open in Android Studio or run `./gradlew :module:assembleDebug`. The debug APK is produced at `module/build/outputs/apk/debug/module-debug.apk`.

## License
GPL-3.0. This project is intended as a compatible derivative/work based on SmartIsland. Preserve upstream notices and provide corresponding source for distributed binaries.
