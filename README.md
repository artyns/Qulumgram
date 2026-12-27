# Qulumgram

Android Telegram-client starter project using Kotlin + Jetpack Compose.

## Build APK with GitHub Actions

1. Create a GitHub repository named `Qulumgram`.
2. Upload all files from this project, preserving the folder structure.
3. Push to `main` (or `master`).
4. Open the repository's **Actions** tab.
5. Open **Build Qulumgram APK** and download the `Qulumgram-debug` artifact.

## Important status

This first build is a UI starter: it displays sample chat rows and does not sign in to Telegram or send real messages yet.

The next development step is integrating the official TDLib Android JNI library (`libtdjni.so`) and its matching Java bindings. TDLib is the official Telegram client library; its Android build instructions are maintained in the TDLib repository:
https://github.com/tdlib/td/tree/master/example/android

Do not put your Telegram API hash, phone number, login code, or session data in the repository.
