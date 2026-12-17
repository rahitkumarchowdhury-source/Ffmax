# Free Fire India Headshot Assistant Panel — Android APK Build Guide

This Android application is built with **Kotlin**, **Jetpack Compose (Material 3)**, and **Jetpack DataStore Preferences** for local persistence on the phone. It is strictly a fair-play sensitivity, drag-training, and crosshair customization assistant—it never modifies Free Fire files, injects code, or provides cheats/aimbots.

---

## Option A: Build APK Using Android Studio (Recommended)

1. **Install Android Studio** (Ladybug / 2024.2 or newer) with Android SDK 35 and JDK 17.
2. **Open Project**:
   - Launch Android Studio → **Open** → select the `android-app/` folder.
   - Wait for Gradle Sync to finish downloading Compose & DataStore dependencies.
3. **Run on Phone or Emulator**:
   - Enable **Developer Options → USB Debugging** on your Android device and connect via USB.
   - Click the green **Run ▶** button to install directly onto your phone.
4. **Build Debug APK**:
   - Top menu: **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
   - Once complete, click **locate** in the notification popup to find:
     `android-app/app/build/outputs/apk/debug/app-debug.apk`
5. **Build Signed Release APK**:
   - Top menu: **Build → Generate Signed Bundle / APK → APK**.
   - Select **Create new...** keystore (save `.jks` securely), fill key alias/password, choose **release**, and click **Create**.
   - Output file: `android-app/app/build/outputs/apk/release/app-release.apk`.

---

## Option B: Build APK via Command Line (Gradle)

1. Ensure `JAVA_HOME` points to JDK 17 and `ANDROID_HOME` points to your Android SDK.
2. Inside the `android-app/` directory, initialize the Gradle wrapper (if not already present) or run system Gradle:
   ```bash
   gradle wrapper --gradle-version 8.9
   ```
3. Build the Debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
   Output: `app/build/outputs/apk/debug/app-debug.apk`
4. Install directly to a connected Android phone via ADB:
   ```bash
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```
