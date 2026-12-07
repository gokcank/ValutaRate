<div align="center">

# Valuta Rate 💱

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-B125EA?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material_3-757575?style=for-the-badge&logo=materialdesign&logoColor=white)
![Room](https://img.shields.io/badge/Room_DB-4285F4?style=for-the-badge&logo=sqlite&logoColor=white)
![Ad-Free](https://img.shields.io/badge/Ad--Free-00C853?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)
![Version](https://img.shields.io/badge/Version-v1.3.1-blue?style=for-the-badge)

<p align="center">
  <img src="./Reddit_Showcase.png" width="100%" alt="Valuta Rate Showcase" />
</p>

</div>

**Valuta Rate** is a modern, **ad-free**, privacy-first currency tracker and converter built natively for Android. Designed with a **Glassmorphism UI** and smooth animations, it provides official daily indicative exchange rates from the **TCMB (Central Bank of the Republic of Turkey)** with full offline caching.

## ✨ Features

- 🏛️ **Official TCMB Rates:** Fetches daily indicative rates directly over HTTPS from the Central Bank of the Republic of Turkey (updated on business days at 15:30 TRT, with automatic fallback across weekends and public holidays).
- 🛡️ **100% Ad-Free & Privacy-First:** Zero ads, zero analytics/tracking SDKs, and no advertising ID (`AD_ID`) permissions.
- 💎 **Glassmorphism UI & Appearance Modes:** Translucent glass cards over animated mesh backgrounds with System / Light / Dark modes and 5 theme palettes (Purple, Ocean, Forest, Sunset, Vice City).
- 📈 **7-Day & 15-Day Trend Charts:** Custom Compose Canvas cubic Bezier charts with interactive touch tooltips and 7-day mini sparklines on currency cards.
- 🔄 **Instant Converter & Image Share:** Real-time multi-currency conversion, starred favorites pinning, and one-tap shareable rate summary cards.
- 🌐 **4-Language Runtime Localization:** Switch seamlessly between **Turkish**, **English**, **German**, and **French**.
- ⚡ **Offline-First Caching:** Persists the latest rates and historical series locally in Room DB so conversions remain available without a connection.

## 🛠 Tech Stack & Architecture

- **Language:** 100% Kotlin (AGP 9.0.1 built-in Kotlin)
- **UI:** Jetpack Compose (Material 3), Edge-to-Edge, Custom Canvas Charts
- **Architecture:** Clean Architecture + MVVM
- **Dependency Injection:** Dagger Hilt
- **Networking:** Retrofit 2 + OkHttp 4 + XML Pull Parser
- **Persistence:** Room Database & DataStore Preferences
- **Concurrency:** Kotlin Coroutines & StateFlow

## 🚀 Getting Started

### Prerequisites
- Android Studio (supporting AGP 9.0.1)
- JDK 17
- Android SDK 36 (minSdk 26)

### Build & Signing Configuration
Debug builds and unit tests compile out of the box without any `local.properties` secrets:

```bash
./gradlew testDebugUnitTest assembleDebug
```

For signed release builds (`./gradlew bundleRelease` / `./gradlew assembleRelease`), place your git-ignored keystore at `app/valutarate.jks` and configure `local.properties` in the project root:

```properties
KEYSTORE_PASSWORD=your_keystore_password
KEY_ALIAS=your_key_alias
KEY_PASSWORD=your_key_password
```

## 📄 Documentation & Releases

- 📋 [Changelog (EN / TR)](./CHANGELOG.md)
- 🔒 [Privacy Policy (TR / EN)](./PRIVACY_POLICY.md)
- ⚖️ [MIT License](./LICENSE)
- 📦 [GitHub Releases](https://github.com/gokcank/ValutaRate/releases)

## 🤝 Contribution
Feedback, bug reports, and pull requests are always welcome. Feel free to open an issue on GitHub.

## 👨‍💻 Developer
Developed with ❤️ by **gokcank** — [Portfolio](https://gokcank.github.io/en) · [GitHub](https://github.com/gokcank)
