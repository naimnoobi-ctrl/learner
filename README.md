# Lingvo — Speak Naturally

Text-only English learning Android app with Bangla meanings.

## Features
- Five learning levels: Easy, Regular, Different, Smart, Advanced
- Sentence list with Bangla meanings
- A → B conversation practice
- Save sentences
- Mark sentences as learned and view progress
- Basic quiz
- No voice/audio features

## Build APK on GitHub
1. Create a new GitHub repository.
2. Upload all files in this project to the repository root.
3. Open the **Actions** tab and enable GitHub Actions if prompted.
4. Push to `main` or `master`, or run **Build Lingvo APK** manually.
5. Open the completed workflow run and download the `Lingvo-debug-apk` artifact.
6. Extract it to get `app-debug.apk`.

## Build locally
Install Android Studio and JDK 17, then run:
```bash
gradle assembleDebug
```
APK output: `app/build/outputs/apk/debug/app-debug.apk`

Package: `com.lingvo.speak`
