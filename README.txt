CryptoPulse Android starter project

This is a real Android Studio project, NOT a compiled APK.

To build an APK on Windows:
1. Install Android Studio with Android SDK 35 and JDK 17.
2. Extract this ZIP, open the CryptoPulseAndroid folder in Android Studio.
3. Allow Gradle sync and dependencies to download.
4. Select Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Find app-debug.apk under app/build/outputs/apk/debug/.

Features: dark mobile UI, Kalshi public API crypto market discovery, YES/NO quotes, search, saved markets, chart-history loading and refresh. Read-only; no orders, login or payments. Live data requires internet and API availability. No guarantee that all cryptocurrencies have a Kalshi prediction market. This is an independent design, not an official Kalshi client.

GITHUB APK BUILD (no Android Studio required):
1. Create a GitHub repository.
2. Upload the CONTENTS of this CryptoPulseAndroid folder to the repository root, including the hidden .github folder.
3. Go to Actions > Build Android APK > Run workflow.
4. When the run succeeds, download the CryptoPulse-debug-APK artifact.
5. Extract the artifact ZIP to obtain app-debug.apk.
This build is not yet tested on GitHub or an Android device.
