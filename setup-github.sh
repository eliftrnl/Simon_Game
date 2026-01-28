#!/bin/bash
# GitHub'a Yükleme Otomasyonu
# Bu script, SimonGame5 projesini GitHub'a yüklemek için gerekli adımları otomatikleştirir.

set -e

echo "════════════════════════════════════════════════════════"
echo "  SimonGame5 - GitHub Yükleme Kurulum Script"
echo "════════════════════════════════════════════════════════"
echo ""

# 1. Git Repository'i başlat
echo "📁 Git repository başlatılıyor..."
git init
echo "✅ Git repository başlatıldı"
echo ""

# 2. Global git config kontrol
echo "🔧 Git konfigürasyonu kontrol ediliyor..."
if ! git config user.email > /dev/null 2>&1; then
    echo "❌ Global git user.email ayarlanmamış!"
    echo "Lütfen şunu çalıştırın:"
    echo "  git config --global user.email 'your-email@example.com'"
    echo "  git config --global user.name 'Your Name'"
    exit 1
fi
echo "✅ Git konfigürasyonu OK"
echo ""

# 3. .gitignore ve diğer dosyaları kontrol
echo "📋 GitHub dosyaları kontrol ediliyor..."
for file in README.md LICENSE CONTRIBUTING.md CODE_OF_CONDUCT.md .gitignore .gitattributes; do
    if [ -f "$file" ]; then
        echo "  ✅ $file"
    else
        echo "  ❌ $file eksik!"
    fi
done
echo ""

# 4. Dosyaları stage'le
echo "📤 Dosyalar staging'e alınıyor..."
git add .
echo "✅ Dosyalar staging'e alındı"
echo ""

# 5. İlk commit
echo "💾 İlk commit yapılıyor..."
git commit -m "Initial commit: SimonGame5 Android Project

- README.md: Proje dokümantasyonu
- LICENSE: MIT License
- CONTRIBUTING.md: Katkıda bulunma rehberi
- CODE_OF_CONDUCT.md: Topluluk davranış kuralları
- .gitignore: Git ignorefile
- .gitattributes: Git attributes

GitHub'a yüklenmek için hazır."

echo "✅ İlk commit başarılı"
echo ""

# 6. Main branch'ine geç
echo "🌿 Branch 'main' olarak ayarlanıyor..."
git branch -M main
echo "✅ Main branch ayarlandı"
echo ""

# 7. Özet
echo "════════════════════════════════════════════════════════"
echo "  ✅ KURULUM BAŞARILI!"
echo "════════════════════════════════════════════════════════"
echo ""
echo "📝 Sonraki Adımlar:"
echo ""
echo "1. GitHub'ta yeni repository oluşturun:"
echo "   - Repository name: SimonGame5"
echo "   - Visibility: Public"
echo "   - 'Initialize this repository with' seçeneklerini SEÇMEYIN"
echo ""
echo "2. Remote repository'i ekleyin:"
echo "   git remote add origin https://github.com/YOUR_USERNAME/SimonGame5.git"
echo ""
echo "3. Kodu push edin:"
echo "   git push -u origin main"
echo ""
echo "4. GitHub sayfasını tamamlayın:"
echo "   - Topics: android, android-game, kotlin-dsl, simon-game, java"
echo "   - Description: Simon Game - Klasik Simon oyununun Android uygulaması"
echo "   - Website (varsa) ekleyin"
echo ""
echo "💡 Daha fazla bilgi için GITHUB_UPLOAD_GUIDE.md'ı okuyun"
echo "════════════════════════════════════════════════════════"
