# PROJECT TITAN — Android MVP v0.1

A phone-first development starter for a native Android AI-agent app.

## What this first milestone includes
- Native Android app using Kotlin + Jetpack Compose.
- TITAN chat-style interface.
- A small local command router for `open youtube` and `open chrome`.
- Safe fallback responses for unsupported commands.
- GitHub Actions workflow that builds a debug APK and uploads it as an artifact.

## What it does NOT include yet
- No real AI model/backend connection.
- No wake-word detection.
- No background microphone listening.
- No persistent chat history.
- No general-purpose control of other apps.

These are intentionally separate milestones. This starter has not been compiled or tested on a physical phone.

## Build from a phone using GitHub
1. Create a GitHub account if you don't already have one.
2. Create a new repository named `project-titan`.
3. Upload the contents of this folder to the repository (not the ZIP itself).
4. Open the repository's **Actions** tab.
5. Run the workflow named **Build TITAN debug APK** (or push a commit to `main`).
6. When the workflow finishes, open the run and download the `titan-debug-apk` artifact.
7. Extract the artifact ZIP and install the APK on your Android phone. Android may ask you to allow installation from the browser/file manager you used. Only install builds you generated from your own repository.

## Build locally
Requires JDK 17 and Gradle 8.9:
`gradle :app:assembleDebug`

The APK output is:
`app/build/outputs/apk/debug/app-debug.apk`

## Next milestones
1. Add voice input/output with explicit microphone permission.
2. Connect a real AI backend without embedding API keys in the APK.
3. Add a tool/agent planner with user confirmation and action verification.
4. Add configurable wake phrases, after testing Android background-service and battery restrictions.
