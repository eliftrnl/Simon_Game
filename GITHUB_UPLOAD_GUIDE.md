# GitHub'a Yükleme Rehberi

Bu rehberi takip ederek SimonGame5 projesini GitHub'a yükleyebilirsiniz.

## Ön Koşullar

- Git yüklü olması
- GitHub hesabı
- Terminal/Command Prompt erişimi

## Adım Adım Yükleme

### 1. GitHub'ta Yeni Repository Oluşturun

1. GitHub'da oturum açın (https://github.com)
2. Sağ üstte "+" simgesine tıklayın
3. "New repository" seçin
4. Repository detaylarını girin:
   - **Repository name**: `SimonGame5`
   - **Description**: `Simon Game - Klasik Simon elektronik oyununun Android uygulaması`
   - **Visibility**: Public (herkese açık)
   - **Initialize this repository with**: Hiçbirini seçmeyin (daha sonra push yapacağız)

5. "Create repository" butonuna tıklayın

### 2. Lokal Repository'i Hazırlayın

Terminal/Command Prompt açın ve proje klasörüne gidin:

```bash
cd /Users/elifturanli/Desktop/SimonGame5
```

### 3. Git'i Başlatın (Eğer Başlatılmamışsa)

```bash
git init
```

### 4. Yeni Dosyaları Ekleyin

```bash
git add .
```

Durumu kontrol edin:
```bash
git status
```

### 5. İlk Commit Yapın

```bash
git commit -m "Initial commit: SimonGame5 Android projesi"
```

### 6. Main Branch'ini Ayarlayın

```bash
git branch -M main
```

### 7. Remote Repository'i Ekleyin

GitHub'tan aldığınız URL'i kullanın (YOUR_USERNAME kısmını değiştirin):

```bash
git remote add origin https://github.com/YOUR_USERNAME/SimonGame5.git
```

Doğrulama:
```bash
git remote -v
```

### 8. Push Yapın

```bash
git push -u origin main
```

Eğer credential hatası alırsanız, GitHub Personal Access Token kullanın:
https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/creating-a-personal-access-token

## GitHub Sayfasını Tamamlayın

### Topics Ekleyin
GitHub repository sayfasında "Add topics" butonuna basın ve şunları ekleyin:
- `android`
- `android-game`
- `kotlin-dsl`
- `simon-game`
- `java`

### Repository Açıklaması Güncelleyin
GitHub sayfasında:
1. "About" (sağ üst) seçin
2. Description'ı düzenleyin
3. Website/Project URL ekleyin (varsa)

### Branch Protection Ayarları (Opsiyonel)
1. Settings → Branches
2. "Add rule" 
3. Branch pattern: `main`
4. "Require pull request reviews before merging" seçin

## Güncel Tutma

Yeni değişiklikler için:

```bash
# Değişiklikleri ekleyin
git add .

# Commit yapın
git commit -m "feat: Yeni özellik açıklaması"

# Push yapın
git push origin main
```

## Versiyon Etiketleri (Tags)

Release sürümleri için:

```bash
# Tag oluşturun
git tag -a v1.0 -m "Version 1.0 Release"

# Tag'ı push edin
git push origin v1.0

# Tüm tag'ları push etmek için
git push origin --tags
```

## GitHub Actions (Opsiyonel - CI/CD)

Otomatik build ve test için `.github/workflows/android-ci.yml` dosyası oluşturabilirsiniz:

```yaml
name: Android CI

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main, develop ]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      - name: Set up JDK 11
        uses: actions/setup-java@v3
        with:
          java-version: '11'
      - name: Build with Gradle
        run: ./gradlew build
      - name: Upload APK
        uses: actions/upload-artifact@v3
        with:
          name: app-debug.apk
          path: app/build/outputs/apk/debug/
```

## README Önerileri

README.md dosyası aşağıdakiler ile güncelleyin:

- Ekran görüntüleri ekleyin
- Gerçek GitHub bağlantılarını güncelleyin
- E-mail adresini doğru URL ile değiştirin

## Kontrol Listesi

- [x] README.md oluşturuldu
- [x] LICENSE eklendi (MIT)
- [x] CONTRIBUTING.md yazıldı
- [x] CODE_OF_CONDUCT.md eklendi
- [x] .gitignore güncelleştirildi
- [x] .gitattributes eklendi
- [ ] GitHub repository oluşturuldu
- [ ] Repository'e push yapıldı
- [ ] Topics eklendi
- [ ] About açıklaması yazıldı
- [ ] Branch protections ayarlandı (opsiyonel)
- [ ] GitHub Actions kuruldu (opsiyonel)

## Sıkça Sorulan Sorular

**S: Dosyaları yanlışlıkla push ettim, geri alabilirim mi?**
A: 
```bash
git reset --hard HEAD~1
git push origin main --force-with-lease
```

**S: Pull request'ı nasıl açarım?**
A: Fork edin, branch oluşturun, değişiklikleri yapın, GitHub'ta PR açın.

**S: .env veya secret dosyalarını yanlışlıkla push ettim?**
A: 
```bash
git filter-branch --tree-filter 'rm -f path/to/file' HEAD
git push origin --force-with-lease
```

## Yardımcı Kaynaklar

- [GitHub Guides](https://guides.github.com/)
- [Pro Git Book](https://git-scm.com/book/en/v2)
- [Android Docs](https://developer.android.com/docs)
- [Gradle Docs](https://docs.gradle.org/)

---

Başarılı yüklemeler dilerim! 🚀
