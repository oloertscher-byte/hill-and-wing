# Hill and Wing: Android app project

This folder is the complete Android project for the game. The whole game is one file, `www/index.html`. The Android part around it is a Capacitor 9 project in `android/`.

| What | Where |
| --- | --- |
| The game (HTML, rules, drawing, music) | `www/index.html` |
| Font (Grandstander, bundled so the app works offline) | `www/fonts/` |
| App name and package name | `capacitor.config.json` |
| App icons and splash screen | `android/app/src/main/res/mipmap-*`, `drawable*/splash.png` |
| Icon for the Play Store listing (512 x 512) | `art/play-store-icon-512.png` |
| Version number | `android/app/build.gradle` (`versionCode`, `versionName`) |

- Package name: `me.loertscher.hillandwing`. You can change it until your first upload to Google Play. After that it is fixed forever.
- Targets Android 16 (API 36), the minimum Google Play requires for new apps since 31 August 2026 (compiled against API 37). Minimum: Android 8 (API 26).
- Works in portrait and landscape (follows the phone's rotation). No ads, no purchases, no internet needed, no permissions.

## 1. Try it on your phone

Copy `Hill and Wing - test app.apk` to the phone and open it. Android asks once whether to allow installing apps from that source; allow it. This test version is signed with a temporary key, so you cannot upload it to Google Play.

## 2. Open the project on your computer

1. Install Android Studio (free, from developer.android.com) and Node.js 24 or newer.
2. In this folder, run `npm install`.
3. In Android Studio, choose Open and pick the `android` folder.
4. Press the green Run button with your phone connected by USB (developer options and USB debugging on), or with an emulator.

## 3. Change the game

1. Edit `www/index.html`.
2. Run `npx cap sync android` to copy it into the Android project.
3. Run again from Android Studio.

## 4. Build the version for Google Play

1. Raise `versionCode` by 1 in `android/app/build.gradle` for every upload.
2. In Android Studio, choose Build > Generate Signed App Bundle or APK > Android App Bundle.
3. The first time, create a new key store. Keep the .jks file and both passwords somewhere safe, for example in a password manager. You need them for every update.
4. Upload the `.aab` file it makes to the Play Console.

## 5. Google Play, in order

1. Create a personal developer account (one-time US$25 fee, ID check of a few days).
2. Create the app and fill in the store listing: name, short and full description, the 512 x 512 icon, a 1024 x 500 feature graphic and at least two phone screenshots.
3. Fill in the content rating questionnaire, target audience, and the Data safety form. The game collects no data.
4. Run a closed test with at least 12 testers, opted in for 14 days in a row.
5. Then apply for production access.
