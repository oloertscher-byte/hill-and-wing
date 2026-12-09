# Testing on the phone

- `docs/index.html` is the game as served by GitHub Pages (same file as `www/index.html`, but fonts and three.js load online).
- The workflow **Test app (APK)** builds "HW Test", a shell app that loads the game from GitHub Pages.
  Install it once from the release **test-app**. Every push to `docs/index.html` shows up on the next start (GitHub Pages caches for up to 10 minutes).
- The test app has its own package id (`me.loertscher.hillandwing.test`), so it can sit next to the real app.
- `android/test-debug.keystore` is a throwaway debug key (password `android`) so every test build can be installed over the last one. Never use it for Google Play.
