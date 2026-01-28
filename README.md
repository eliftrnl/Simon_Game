# Simon Game 🎮

Simon Game, klasik Simon elektronik oyunun Android uygulaması. Artan zorluk seviyeleri ile hafızanızı test edin!

## Özellikler

- 🎨 Modern ve kullanıcı dostu arayüz
- 🎵 Ses efektleri ve görsel geri bildirimler
- 📈 Artan zorluk seviyeleri
- 🎯 Puan sistemi
- 📱 Android 5.0+ (API 24+) desteği

## Ekran Görüntüleri

<!-- Ekran görüntülerini buraya ekleyin -->

## Teknoloji Stack

- **Language**: Java 11
- **Build System**: Gradle (Kotlin DSL)
- **Min SDK**: API 24 (Android 5.0)
- **Target SDK**: API 36 (Android 16)
- **IDE**: Android Studio

### Dependencies
- AndroidX AppCompat
- Material Design 3
- AndroidX Activity
- AndroidX ConstraintLayout

## Kurulum

### Gereksinimler
- Android Studio (2023.1 veya üzeri)
- JDK 11 veya üzeri
- Gradle 8.0+

### Adımlar

1. Repoyu klonlayın:
```bash
git clone https://github.com/elifturanli/SimonGame5.git
cd SimonGame5
```

2. Android Studio'da açın:
- Android Studio'yu başlatın
- "Open" seçeneğini tıklayın
- Proje klasörünü seçin

3. Projeyi derleyin:
```bash
./gradlew build
```

4. Uygulamayı çalıştırın:
```bash
./gradlew installDebug
```
veya Android Studio'dan "Run" tuşuna basın.

## Nasıl Oynanır

1. **Başlat**: "Start" butonuna basarak oyunu başlatın
2. **Serinizi Takip Edin**: Oyun renkleri ve seslerle dizi gösterir
3. **Tekrarlayın**: Aynı sırayı tekrarlayın
4. **Her Tur Zor**: Her başarılı tur, yeni bir renk eklenir
5. **Hata**: Yanlış rengi seçerseniz oyun biter

## Geliştirme

### Proje Yapısı

```
SimonGame5/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/          # Java kaynak kodları
│   │   │   ├── res/           # Kaynaklar (layout, drawable, etc.)
│   │   │   └── AndroidManifest.xml
│   │   ├── test/              # Unit testler
│   │   └── androidTest/       # Instrumented testler
│   └── build.gradle.kts
├── gradle/                    # Gradle wrapper
├── build.gradle.kts           # Root build dosyası
├── settings.gradle.kts        # Proje ayarları
└── README.md
```

### Derleme Komutları

```bash
# Release build
./gradlew assembleRelease

# Debug build
./gradlew assembleDebug

# Testleri çalıştır
./gradlew test

# Instrumented testler
./gradlew connectedAndroidTest

# ProGuard ile uygulamayı derle
./gradlew assembleRelease
```

## Katkıda Bulunma

Katkılarınızı bekliyoruz! Lütfen [CONTRIBUTING.md](CONTRIBUTING.md) dosyasını okuyun.

## Lisans

Bu proje [MIT License](LICENSE) altında lisanslanmıştır. Detaylar için [LICENSE](LICENSE) dosyasını görebilirsiniz.

## İletişim

- **E-posta**: elifturanli@example.com
- **GitHub**: [@elifturanli](https://github.com/elifturanli)

## Teşekkürler

- Android Developer Community
- Material Design Guidelines

---

**Not**: Bu proje eğitim amaçlı geliştirilmiştir.
