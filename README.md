# Liquid Workout — GitHub Actions APK build

## Build the APK in the cloud
1. Create a GitHub account (if you don't already have one).
2. On GitHub, create a new repository. You can name it `liquid-workout`.
3. Upload **all files and folders from this ZIP** to the repository. Make sure `.github/workflows/build-apk.yml` is included. On a phone, GitHub's website may hide dot-folders; if so, use GitHub's upload page in your browser with desktop-site mode.
4. Open the repository's **Actions** tab.
5. Select **Build Android APK** and tap **Run workflow** (or wait for the first push build).
6. When the run finishes with a green check, open it and download the artifact named `liquid-workout-debug-apk`.
7. Extract the artifact ZIP; inside is `app-debug.apk`. Tap it to install.

## Included app
- Android home-screen widget.
- Monday / Wednesday / Friday routine selector and weekday default.
- Three sample workout days, dark translucent glass-style panel, progress display and rest button.

## Important limitations of this starter build
- Android launchers control widget rendering. This uses a translucent dark panel and glass-like outline; true live background blur is not guaranteed.
- The timer starts at 90 seconds, but this starter version does not refresh the countdown every second in the background.
- Exercise list interaction is a prototype, not a fully editable workout editor.
