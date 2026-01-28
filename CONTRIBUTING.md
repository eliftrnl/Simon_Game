# Katkıda Bulunma Rehberi

SimonGame5 projesine katkıda bulunduğunuz için teşekkür ederiz! Aşağıdaki rehberi izleyerek katkıda bulunabilirsiniz.

## Başlamadan Önce

1. Bu projeyi forklayın
2. Repoyu klonlayın:
```bash
git clone https://github.com/YOUR_USERNAME/SimonGame5.git
```

3. Yeni bir branch oluşturun:
```bash
git checkout -b feature/amazing-feature
```

## Geliştirme Süreci

### 1. Kod Yazma Kuralları

- Java 11 uyumluluğunu sağlayın
- Kodunuzu yorum ile açıklayın
- Anlamlı değişken ve metod adları kullanın
- Code style: Android Code Style Guidelines
- Max line length: 100 karakter

### 2. Test Etme

Kodunuzu göndermeden önce test edin:

```bash
# Unit testler
./gradlew test

# Instrumented testler
./gradlew connectedAndroidTest

# Build kontrolü
./gradlew build
```

### 3. Lint Kontrolleri

Lint uyarılarını giderin:
```bash
./gradlew lint
```

## Commit Mesajları

Commit mesajlarını şu formatta yazın:

```
[Type]: Description

- Detailed explanation point 1
- Detailed explanation point 2
```

### Types:
- `feat:` Yeni özellik
- `fix:` Hata düzeltmesi
- `refactor:` Kod yeniden düzenlemesi
- `test:` Test ekleme/güncelleme
- `docs:` Dokümantasyon güncellemesi
- `style:` Kod stili değişikliği
- `chore:` Diğer değişiklikler

### Örnek:
```
feat: Yeni zorluk seviyesi eklendi

- Hard modu oyunculara yeni bir zorluk derecesi sunuyor
- Başarılı tur sayısına göre puan hesaplandı
- Unit testler eklendi
```

## Pull Request Süreci

1. Kodunuzu push edin:
```bash
git push origin feature/amazing-feature
```

2. GitHub'da Pull Request oluşturun
3. PR açıklamasında şunu ekleyin:
   - Ne değişti?
   - Neden değişti?
   - Nasıl test edildi?
   - Ekran görüntüleri (varsa)

4. Code review beklemeye başlayın

### PR Şablonu

```markdown
## Açıklama
Bu PR'ı açıklamak için birkaç cümle yazın.

## Değişiklik Türü
- [ ] Hata düzeltmesi
- [ ] Yeni özellik
- [ ] Breaking change
- [ ] Dokümantasyon güncellemesi

## Nasıl Test Edildi?
Değişiklikleri nasıl test ettiğinizi açıklayın.

## Ekran Görüntüleri (varsa)
UI değişiklikleri için ekran görüntüleri ekleyin.

## Checklist
- [ ] Kodumda lint hataları yok
- [ ] Testlerim geçti
- [ ] Dokumentasyon güncelledim
- [ ] Commit mesajlarım açık ve anlaşılır
```

## Raporlama

### Bug Raporlama

Issue açarken şunları ekleyin:
- Adım adım reproduksiyon
- Beklenen davranış
- Gerçek davranış
- Android versiyonu
- Device modeli

### Özellik İsteği

Issue başlığını `[FEATURE]` ile başlatın:
```
[FEATURE]: Yeni özellik adı

Açıklama...
```

## Stil Kılavuzu

### Java Kodu
```java
// Class adları PascalCase
public class GameController {
    
    // Sabitler UPPER_SNAKE_CASE
    private static final int MAX_LEVEL = 10;
    
    // Değişkenler camelCase
    private int currentScore;
    
    // Metodlar camelCase, action ile başla
    public void startGame() {
        // İmplemantasyon
    }
}
```

### XML Kaynakları
- Layout dosyaları: `activity_name.xml`, `fragment_name.xml`
- Drawable dosyaları: `ic_name.xml`
- Values dosyaları: `strings.xml`, `colors.xml`, `dimens.xml`

## Sık Sorulan Sorular

**S: Hangi Android versiyonuna hedef almalı?**
A: Minimum SDK 24, Target SDK 36

**S: ProGuard kullanmalı mıyım?**
A: Development'da hayır, release'de evet

**S: Başlangıç olarak hangi issue'ları seçmeliyim?**
A: `good first issue` etiketli issue'ları seçin

## İletişim

Sorularınız varsa:
- GitHub Discussions açın
- Issue olarak rapor edin
- E-mail: elifturanli@example.com

## Lisans

Bu projeye katkıda bulunarak, katkılarınızın MIT License altında lisanslandığını kabul etmiş olursunuz.

---

Yeniden teşekkür ederiz! 🎉
