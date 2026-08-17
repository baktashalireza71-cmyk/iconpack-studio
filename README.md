# Android Adaptive Icon Pack with Jetpack Compose

A production-grade Android Icon Pack built with Kotlin, Jetpack Compose, Material 3, and full launcher compatibility.

## Features
- **Samsung Theme Park / Good Lock** detection via `com.fede.launcher.THEME_ICONPACK` category.
- **Universal Launchers**: Nova, Lawnchair, Smart Launcher, Niagara, Action, ADW, GO Launcher, Apex, POCO, OnePlus.
- **Adaptive Icons**: Foreground + Background + Android 13+ Monochrome layers.
- **Descriptors**: `appfilter.xml`, `drawable.xml`, `iconpack.xml` in both `assets/` and `res/xml/`.
- **Jetpack Compose UI**: Searchable icon gallery, Launcher 1-tap applier, Icon Request tool with XML component generator.

## How to Build & Run:
1. Open Android Studio (Ladybug 2024.2+ or newer).
2. Click **Open** and select this extracted directory.
3. Allow Gradle sync to complete (Uses JDK 17 or 21).
4. Run on any Android device / emulator (Android 8.0 Oreo / API 26 to Android 15 / API 35).
5. Deploy to Google Play Store or sideload APK.
