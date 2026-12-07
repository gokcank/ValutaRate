# Changelog

All notable changes to **Valuta Rate** are documented in this file.  
**Valuta Rate** için tüm önemli sürüm değişiklikleri aşağıda listelenmektedir (en yeniden en eskiye).

---

## [v1.3.1] — 2026-12-07

### 🇬🇧 English
- **Completely Ad-Free & Privacy-First:** Removed Google AdMob, UMP consent flow, `AD_ID` / AdServices permissions, and all ad-related dependencies.
- **Edge-to-Edge & Dynamic System Bars:** Removed deprecated XML bar color attributes and synced status/navigation bar icon contrast with the in-app Light/Dark theme selection.
- **Build Stack & R8 Upgrade:** Upgraded to AGP `9.0.1` (built-in Kotlin), Kotlin `2.3.20`, KSP `2.3.9`, Hilt `2.59.2`, Room `2.7.1`, AndroidX Core `1.18.0`, and Activity `1.13.0` (Android 15 edge-to-edge support); removed unused Vico chart dependencies.
- **UI & Chart Sheet Polish:** Increased historical chart bottom sheet opacity for better legibility and updated `GlassCard` to follow the in-app theme selection rather than only the system theme.
- **Full 4-Language Localization (`TR / EN / DE / FR`):** Localized Appearance Mode labels, chart tooltips, `7/15 Days` filter chips, chart date formatting, Converter empty/error states, currency display names, and share card number/date formatting.
- **About & Repo Links:** Displayed `versionCode` alongside `versionName` (`v1.3.1 (8)`), updated Portfolio link to `https://gokcank.github.io/` (`tr` / `en`), pointed Privacy Policy to the raw GitHub URL, made `PRIVACY_POLICY.md` bilingual, and refreshed `README.md`.

### 🇹🇷 Türkçe
- **Tamamen Reklamsız ve Gizlilik Odaklı:** Google AdMob, UMP onay akışı, `AD_ID` / AdServices izinleri ve tüm reklam bağımlılıkları kaldırıldı.
- **Uçtan Uca Ekran ve Dinamik Sistem Çubukları:** Eski XML durum/gezinme çubuğu renk tanımları temizlendi; sistem çubuğu simge kontrastı uygulama içi Açık/Koyu tema seçimine bağlandı.
- **Derleme Altyapısı ve R8 Güncellemesi:** AGP `9.0.1` (yerleşik Kotlin), Kotlin `2.3.20`, KSP `2.3.9`, Hilt `2.59.2`, Room `2.7.1`, AndroidX Core `1.18.0` ve Activity `1.13.0` sürümlerine yükseltildi; kullanılmayan Vico grafik bağımlılıkları temizlendi.
- **Grafik Alt Sayfası ve Tema Cilası:** Grafik alt sayfasının arka plan opaklığı okunabilirlik için artırıldı; cam kartlar (`GlassCard`) artık sistem teması yerine uygulama içi tema seçimine uyuyor.
- **Uygulama Geneli 4 Dil Desteği (`TR / EN / DE / FR`):** Görünüm Modu başlık ve seçenekleri, grafik dokunma/veri yok mesajları, `7/15 Gün` sekmeleri, grafik tarih biçimi, Çevirici boş/hata durumları ve paylaşım kartı sayı/tarih biçimlendirmeleri 4 dile bağlandı.
- **Hakkında ve Depo Bağlantıları:** Hakkında kartında sürüm adı yanında sürüm kodu (`v1.3.1 (8)`) gösterildi, Portfolio bağlantısı `https://gokcank.github.io/` (`tr` / `en`) ve Gizlilik Politikası ham GitHub bağlantısı olarak güncellendi; `PRIVACY_POLICY.md` iki dilli yapılıp `README.md` yenilendi.

---

## [v1.3.0] — 2026-08-25

### 🇬🇧 English
- **Bezier Trend Charts:** Added smooth cubic Bezier curves, gradient fill, interactive touch/drag tooltips, and `7D / 15D` range filters on the historical chart sheet.
- **Home Screen Sparklines:** Added 7-day mini trend sparkline charts directly inside currency cards.
- **Visual & Navigation Polish:** Added modular gradient borders to `GlassCard`, smooth slide/fade navigation transitions, immediate chart sheet opening, and a modernized About branding section.
- **Release & Monetization:** Enabled full native debug symbols (`debugSymbolLevel = "FULL"`) and temporarily re-enabled adaptive banner ads with UMP consent.

### 🇹🇷 Türkçe
- **Bezier Trend Grafikleri:** Geçmiş kur grafiğine kübik Bezier eğrileri, gradyan dolgu, dokunmatik/sürüklemeli bilgi kutucukları ve `7G / 15G` aralık filtreleri eklendi.
- **Ana Ekran Sparkline Grafikleri:** Kur kartlarının içine 7 günlük mini trend grafikleri eklendi.
- **Görsel ve Geçiş İyileştirmeleri:** `GlassCard` bileşenine modüler gradyan kenarlık, yumuşak sayfa/veri geçiş animasyonları, anında açılan grafik alt sayfası ve yenilenen Hakkında bölümü getirildi.
- **Yayın ve Reklam:** Tam hata ayıklama sembolleri (`debugSymbolLevel = "FULL"`) açıldı ve UMP onaylı uyarlanabilir banner reklamlar geçici olarak yeniden etkinleştirildi.

---

## [v1.2.2] — 2026-08-25

### 🇬🇧 English
- **R8 Full Mode:** Enabled R8 full-mode shrinking and expanded ProGuard keep rules for Hilt, Room, Retrofit/Gson, and domain/DTO models.
- **Android 15 Edge-to-Edge Compliance:** Updated AdMob SDK to `23.6.0` and cleaned up deprecated theme APIs.
- **CI Pipeline:** Added GitHub Actions workflow (`android_ci.yml`) for unit tests and debug APK builds.

### 🇹🇷 Türkçe
- **R8 Tam Modu:** R8 tam kod küçültme modu etkinleştirildi; Hilt, Room, Retrofit/Gson ve model sınıfları için ProGuard koruma kuralları eklendi.
- **Android 15 Uçtan Uca Uyumluluğu:** AdMob SDK `23.6.0` sürümüne güncellendi ve eski tema API'leri temizlendi.
- **CI Altyapısı:** Birim testleri ve debug APK derlemesi için GitHub Actions iş akışı (`android_ci.yml`) eklendi.

---

## [v1.2.1] — 2026-07-24

### 🇬🇧 English
- **Dynamic TCMB Holiday Fallback:** Replaced static holiday assumptions with day-by-day fallback to the most recent published TCMB XML feed across weekends and public holidays.
- **Edge-to-Edge & Shrinking:** Added `enableEdgeToEdge()`, enabled resource shrinking (`isShrinkResources`), and applied Play Console quality fixes.
- **Temporary Ad Pause:** Paused ads during the AdMob policy review period.

### 🇹🇷 Türkçe
- **Dinamik TCMB Tatil Geri Çekilmesi:** Hafta sonları ve resmi tatillerde sabit takvim yerine son yayımlanan TCMB kur bültenine gün gün geri dönme mantığı eklendi.
- **Uçtan Uca ve Küçültme:** `enableEdgeToEdge()` ve kaynak küçültme (`isShrinkResources`) eklendi; Play Console kalite iyileştirmeleri yapıldı.
- **Geçici Reklam Duraklatması:** AdMob inceleme süreci boyunca reklamlar geçici olarak kapatıldı.

---

## [v1.2.0] — 2026-07-19

### 🇬🇧 English
- **Glassmorphism Overhaul & Shimmer:** Introduced translucent glass cards, shimmer loading placeholders, haptic feedback, and the initial 7-day historical chart bottom sheet.
- **Shareable Conversion Cards:** Added one-tap PNG summary card export from the Converter screen.
- **TCMB Info & Banners:** Added the TCMB 15:30 rate timestamp banner and adaptive bottom banner ads.

### 🇹🇷 Türkçe
- **Glassmorphism Tasarım ve Shimmer:** Yarı saydam cam kartlar, shimmer yükleme efektleri, dokunsal geri bildirim ve 7 günlük geçmiş kur grafiği alt sayfası eklendi.
- **Görsel Kur Paylaşımı:** Çevirici ekranından tek dokunuşla PNG kur özet kartı paylaşma özelliği eklendi.
- **TCMB Bilgi Kartı ve Banner:** TCMB 15:30 kur saati bilgi kartı ve uyarlanabilir alt banner reklamları eklendi.

---

## [v1.1.1] — 2026-07-14

### 🇬🇧 English
- **Unified List & Favorites Pinning:** Removed the separate Favorites tab; starred currencies now float directly to the top of the main and converter lists with popularity-based sorting.
- **Developer Links:** Added GitHub and Portfolio links to the Settings / About section.

### 🇹🇷 Türkçe
- **Tek Liste ve Favori Sabitleme:** Ayrı Favoriler sekmesi kaldırıldı; yıldızlanan para birimleri popülerlik sıralamasıyla doğrudan ana liste ve çevirici üstüne taşındı.
- **Geliştirici Bağlantıları:** Ayarlar / Hakkında bölümüne GitHub ve Portfolio bağlantıları eklendi.

---

## [v1.1.0] — 2026-07-10

### 🇬🇧 English
- **Appearance Mode & Offline Cache:** Added System / Light / Dark appearance selector, updated Room database schema for offline currency caching, and refined Settings / Converter layouts.

### 🇹🇷 Türkçe
- **Görünüm Modu ve Çevrimdışı Önbellek:** Sistem / Açık / Koyu görünüm modu seçici eklendi, çevrimdışı kur önbelleği için Room veritabanı şeması güncellendi ve Ayarlar / Çevirici düzenleri iyileştirildi.

---

## [v1.0.0] — 2026-07-06

### 🇬🇧 English
- **Initial Release:** Official TCMB indicative exchange rates, multi-currency converter, Room offline storage, 5 theme palettes, and runtime Turkish / English / German / French localization under package `com.gokcank.valutarate`.
- **Release Readiness:** Added release keystore signing, R8/ProGuard minification, privacy policy, and MIT License.

### 🇹🇷 Türkçe
- **İlk Yayın:** `com.gokcank.valutarate` paketi altında resmi TCMB gösterge kurları, çoklu döviz çevirici, Room çevrimdışı depolama, 5 tema paleti ve anlık Türkçe / İngilizce / Almanca / Fransızca dil desteği.
- **Yayın Hazırlığı:** Release keystore imzalama, R8/ProGuard küçültme, gizlilik politikası ve MIT Lisansı eklendi.
