# Android Capture Policy Lab

[Download the signed classroom APK](https://raw.githubusercontent.com/JaimeB04/android-capture-policy-lab/main/download/capture-policy-lab.apk) · Android 7.0 or later.

Version 1.2 groups the fictional origin, destination, and service below the specimen. The LAB ONLY header and trial switch stay visible while scrolling. Opening the protected window carries the current detail scroll position into the paired trial.

Open the downloaded APK on a lab phone and follow the Android installer. If local installation is restricted on a managed device, use an approved classroom device. Launch **Capture Policy Lab**. Both windows draw the same fictional route and hand-drawn grid with a permanent **LAB ONLY** watermark. The grid carries no payload. The app works offline and requests no permissions.

## Run a paired capture experiment

1. Record your device model, Android version, profile (personal or managed), and any known administrator capture restriction. Keep the device, profile, orientation, and capture settings fixed for both trials.
2. In **Baseline window**, press Power and Volume Down together, or use the device's standard screenshot control. Review the saved image for the route and watermark. Record the exact message if Android declines.
3. Tap **Open protected window**. Wait for the heading to change. Repeat the same screenshot action. Record whether an image was saved and whether the specimen is visible.
4. Return to baseline. Start the built-in screen recorder from Quick Settings with audio off. Select this lab app if app-only recording is offered. Hold baseline for five seconds, open the protected window for five seconds, then return to baseline for five seconds. Stop and review the saved recording. Record the visibility of the watermark in each segment, including whether baseline visibility returned. If your device lacks a recorder, mark that trial unavailable.

| Trial | Prediction if capture is permitted for this profile | Observed result / OS message |
| --- | --- | --- |
| Baseline screenshot | Route and watermark visible | |
| Protected screenshot | Capture declined or specimen omitted | |
| Recording, baseline → protected → baseline | Visible → omitted or blank → visible, if recording continues | |

A working baseline establishes that the capture method can see the specimen on that device. If baseline is also blocked, the comparison is inconclusive. Record the restriction and any recorder-specific behavior. System bars or recorder controls may appear even when the specimen is hidden. [Android screenshot and recorder controls](https://support.google.com/android/answer/9075928)

## Two scopes of policy

The protected activity sets FLAG_SECURE on its own window before attaching the shared specimen view. The baseline activity uses the default window flags. Android uses the secure flag when handling screenshots and output to non-secure displays. The exact refusal message or recorded frame can depend on the OS and recorder. [Android window security guidance](https://developer.android.com/security/fraud-prevention/activities)

An authorized device-policy controller can separately disable capture with DevicePolicyManager.setScreenCaptureDisabled. The restriction can cover a managed profile or a broader device scope depending on ownership and how policy is applied. Apps within that scope can be affected even when they use default window flags. This demo only sets an activity window flag. [Android device policy API](https://developer.android.com/reference/android/app/admin/DevicePolicyManager#setScreenCaptureDisabled(android.content.ComponentName,%20boolean))

## Build and verification

Install Python 3, JDK 17, Android SDK Platform 35 and Build Tools 35.0.0. Set JAVA_HOME to the JDK and ANDROID_HOME to the SDK. From this directory run:

    python build.py

The script compiles the Java sources, packages and aligns the APK, signs it with a local classroom key under ~/.android, and verifies its signature before writing download/capture-policy-lab.apk. The local build key is machine-specific. For a rebuild signed with another key, uninstall the earlier demo before installation.

The published build passed Android APK signature verification (v2 and v3) and package inspection (launcher activity, minimum API 24, target API 34). On an Android 10 (API 29) x86_64 emulator, v1.2 installed over the signed v1.1 APK. The baseline screen displayed the specimen and trip fields. Android screencap returned an image in baseline and no image in the protected trial. Android screenrecord showed visible baseline content, a black protected area, and visible baseline content again. Physical Galaxy hardware and its Quick Settings recorder were not tested. Use the table above for your own device observations.
