# Kumar 999 — AI Video Generator

A blue-and-white Android Text-to-Video dashboard.

## Current app screen
- Opens directly to the video dashboard (no demo login screen).
- Text prompt field.
- Video duration: 10, 20, 30, 45, or 60 seconds.
- Quality selection: 720p HD or 4K.
- Generate button validates the prompt and prepares the selected generation request.

## Important: AI server not connected yet
This build is the Android dashboard only. It does not generate a real video until a video-generation backend and model are connected. The Generate button currently confirms the selected prompt, duration, and quality and explains that server integration is pending. The 4K option is a requested output setting; actual support depends on the future model/server.

When adding the backend, keep provider/API secrets on the server, never inside the APK.

## Build
Open the repository's **Actions** tab and run **Build Kumar 999 APK** (or push a commit). When the workflow succeeds, download the `kumar-999-debug-apk` artifact from the workflow run.
