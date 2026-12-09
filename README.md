# Kumar 999 — AI Video Generator

Blue + white Android starter app.

## Included in this first version
- Login screen (demo credentials: `aivideo` / `1234`)
- Change password in Settings
- Initial display of 10 coins
- Text-to-video prompt screen
- Image picker using Android Photo Picker (no broad gallery permission needed)
- Duration choices from 10 seconds to 1 minute
- GitHub Actions workflow to build a debug APK

## Important limitations
This is a starter UI, not a working AI video generator yet. The Generate button is a placeholder until a video-generation provider API and secure backend are configured. The 10-coin display is currently a UI placeholder and is not yet a server-enforced wallet. Demo login/password storage is local and is not suitable for production accounts. Do not use this demo password for any other account.

## Build
Open the repository's **Actions** tab and run **Build Kumar 999 APK** (or push a commit). When the workflow succeeds, download the `kumar-999-debug-apk` artifact from the workflow run.
