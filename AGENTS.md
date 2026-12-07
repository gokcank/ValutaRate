# ValutaRate

Android currency tracker and converter (`com.gokcank.valutarate`) built on the Central Bank of Turkey's (TCMB) official
indicative rates, ad-free with offline cache and TR/EN/DE/FR UI.

## Build & test
- JDK 17; AGP 9.0.1; Gradle wrapper 9.1.0; compile/target SDK 36, minSdk 26.
- Debug APK: `./gradlew assembleDebug`
- Release AAB: `./gradlew bundleRelease` (R8 full mode, resource shrinking, full native debug symbols)
- Unit tests: `./gradlew testDebugUnitTest`
- Lint: `./gradlew lint` (non-blocking: `abortOnError = false`)
- CI: `.github/workflows/android_ci.yml` (testDebugUnitTest + assembleDebug on push/PR to `master`/`main`).
- Default branch is `master`.
- `local.properties` keys read by the build: `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`. Keystore path is
  `app/valutarate.jks` (git-ignored). Without them, the release build is unsigned.
- Git: permanent agent push grant for verified commits on `master` (project exception to global no-push rule, 2026-12-07).

## Layout
- Clean Architecture + MVVM + Hilt under `app/src/main/java/com/gokcank/valutarate/`:
  `data/` (Retrofit/OkHttp, `remote/tcmb/` XML feed + parser, Room cache), `domain/`, `presentation/`
  (`screens/`, `components/` incl. `GlassCard`, `LineChart`, `Sparkline`; `localization/`; `navigation/`), `di/`.
- Theme lives in `ui/theme/`.
- UI strings live in `presentation/localization/AppStrings.kt` (TR, EN, DE, FR, switchable at runtime), not in
  `res/values*/strings.xml`. Add every new string in all four languages.

## Project rules
- TCMB is the only rate source. Feeds: `https://www.tcmb.gov.tr/kurlar/today.xml` and
  `https://www.tcmb.gov.tr/kurlar/YYYYMM/DDMMYYYY.xml`. HTTPS only.
- TCMB numbers use decimal commas: normalize `,` to `.` and parse with `Locale.US`.
- No XML on weekends/holidays: step back day by day to the last published date; never hard-code a holiday calendar.
- Rates are fixed at 15:30 Turkey time; before that, show the previous business day. Show a static timestamp, no countdown.
- Charts are custom Compose Canvas (`LineChart`, `Sparkline`); do not add a chart library.
- Ad-free app: do not add AdMob/UMP SDKs or `AD_ID` permissions.
- R8 full mode is on: every Room entity/DAO, Retrofit model and serialized class needs keep rules in `app/proguard-rules.pro`.
- Bottom sheets open immediately with a shimmer; data loads after.
- Play Console "What's new": max 500 characters per language; write TR, EN, DE, FR, ~150–250 characters each.
- Commit messages: conventional commits (`feat(ui): ...`, `fix(chart): ...`).

## Status (as of 2026-12-07)
- Project status: **active** (source of truth: the brain page).
- `v1.3.1` (`versionCode = 8`), ad-free release submitted to Google Play production review (Play production currently at `v1.3.0` / `7`).
- Tests are minimal (one unit test file, one instrumented test).

## Open items
- Play Console post-review: verify Data Safety (`No data collected`), finish Non-trader declaration (deadline Feb 2027), and remove/hide ValutaRate ad units in AdMob console.
- UI micro-polish of the Converter screen.
- Backlog, only on request: crypto rates, home-screen widget, rate alerts.

## More context
Background, decisions and history are in the second brain: `/home/gokcank/ikinci-beyin/projects/valutarate.md` (read on demand).
