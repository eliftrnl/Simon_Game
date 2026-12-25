# Simon Game

[English](README.md)

[![Android CI](https://github.com/eliftrnl/Simon_Game/actions/workflows/android.yml/badge.svg)](https://github.com/eliftrnl/Simon_Game/actions/workflows/android.yml)

Klasik Simon hafıza oyununun Android uygulaması. Oyun her turda diziye yeni bir renk ekler, oyuncu diziyi aynı sırayla tekrarlar.

## Ekran görüntüleri

![Simon Game ekranları](docs/images/screens.png)

## Özellikler

- Her turda uzayan ve hızlanan renk dizisi
- Renk düğmelerinde animasyonlu geri bildirim
- Oyuncu adına göre puan kaydı
- Cihazda saklanan ilk 10 skor tablosu

## Nasıl oynanır?

1. Adını yaz ve oyunu başlat.
2. Yanan renkleri izle.
3. "Your turn!" yazınca aynı sırayla renklere dokun.
4. Her doğru tur 10 puan kazandırır. Yanlış renkte oyun biter.

## Teknolojiler

- Java 11, Android SDK (en az API 24 / Android 7.0, hedef API 36)
- Material Design, ConstraintLayout, RecyclerView
- SharedPreferences ve JSON ile skor saklama
- Gradle (Kotlin DSL), GitHub Actions

## Çalıştırma

```bash
git clone https://github.com/eliftrnl/Simon_Game.git
cd Simon_Game
./gradlew installDebug
```

Android Studio'da açıp **Run** düğmesiyle de çalıştırabilirsin.

## Kod yapısı

| Sınıf | Görev |
|---|---|
| `UsernameActivity` | Oyuncu adı ve skor tablosu |
| `GameActivity` | Dizi üretimi, animasyon ve oyun kuralları |
| `ScoreboardActivity` | Sonuç ekranı ve skor kaydı |
| `LeaderboardAdapter` | Skor listesi |

## Lisans

[MIT](LICENSE)
