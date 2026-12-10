# kotlin-ogreniyorum

Bilgisayar Programcılığı (3+1) öğrencisiyim. İşletmede eğitimime başlamadan önce Kotlin ve Android'i sıfırdan öğreniyorum. Notlarım, alıştırmalarım ve projelerim bu repoda.

## Hedef

- Kotlin temellerini öğrenmek
- Android uygulaması geliştirmeyi öğrenmek (Jetpack Compose)
- REST API'den veri çekmek (Retrofit)
- Android TV / box mantığını anlamak
- İşletmede eğitime hazır bir şekilde GitHub'da 2 küçük proje olması

## Ücretsiz Kaynaklar

### Türkçe

| Kaynak | Ne için | Not |
|---|---|---|
| BTK Akademi: Atıl Samancıoğlu, "Kotlin İle Android Mobil Uygulama Geliştirme Eğitimi" (temel + ileri) | Ana kurs | akademi.btk.gov.tr, ücretsiz, sertifikalı |
| Turkcell Geleceği Yazanlar: Kotlin eğitimi | Kotlin'e giriş | Yaklaşık 7 saat |
| Mobilhanem Kotlin eğitimleri | Yan kaynak | Türkçe anlatım |

### İngilizce (resmi, ücretsiz)

| Kaynak | Ne için | Adres |
|---|---|---|
| Android Basics with Compose | Sıfırdan Android + Kotlin | developer.android.com/kotlin/androidbasics |
| Kotlin Bootcamp for Programmers | Kotlin dilini derinlemesine | developers.google.com/codelabs/kotlin-bootcamp-introduction |
| Kotlin Interaktif Tur / Koans | Tarayıcıda alıştırma | play.kotlinlang.org |
| Kotlin dokümantasyonu | Referans | kotlinlang.org/docs |
| freeCodeCamp: Learn Kotlin in 14 Hours | Yan kaynak, video | YouTube |

İngilizcen A1 olduğu için **ana kurs olarak BTK Akademi'yi** al, Google'ın kurslarını yanında kod örnekleri ve alıştırmalar için kullan. Çeviri aracı ve kod örnekleri çok yardımcı olur.

## 8 Haftalık Plan

Python çalışmanla çakışmaması için hafta içi Kotlin'e günde yaklaşık 1,5 saat, Python'a 45 dk ayır. Hafta sonu bir proje günü yap.

| Hafta | Konu | Kaynak | Repoya atılacak |
|---|---|---|---|
| 1 | Kotlin temelleri: değişkenler, fonksiyonlar, koşullar, döngüler | BTK temel kurs + Kotlin Koans | `01-temeller/` |
| 2 | Sınıflar, nesneler, null safety, lambda, map/filter | BTK temel kurs + Kotlin Bootcamp | `02-oop-ve-koleksiyonlar/` |
| 3 | Android Studio, ilk uygulama, Compose'a giriş | Android Basics with Compose (1-2. ünite) | `03-ilk-uygulamalar/` |
| 4 | Arayüz: Compose bileşenleri, liste, navigasyon | Android Basics with Compose (3-4. ünite) | `04-arayuz/` |
| 5 | Yaşam döngüsü, ViewModel, state | Android Basics with Compose + BTK ileri kurs | `05-state-viewmodel/` |
| 6 | İnternetten veri çekme: Retrofit, JSON | Android Basics with Compose (5. ünite) | `06-api/` |
| 7 | **Proje:** API'den film/dizi listeleyen uygulama | Kendi projen | `proje-film-uygulamasi/` |
| 8 | Android TV / D-pad ile gezinme, projeyi toparla | Android TV dokümanı + yan kaynaklar | projeyi geliştir, README yaz |

Staj yeri Compose mu XML mi kullanıyor öğrenince 3-5. haftaları ona göre değiştir. XML kullanıyorlarsa BTK kursu zaten büyük ölçüde XML anlatıyor olabilir.

## Günlük Çalışma Akışı

1. 15 dk: dünün notlarına bak
2. 60 dk: kurs videosu/codelab, **koduyla birlikte yaz**
3. 15 dk: kendi alıştırmanı yaz (video bitmeden hiçbir şey kopyalama)
4. 5 dk: `notlar.md` dosyasına 3-5 cümle not yaz, commit at

## Repo Yapısı

```
kotlin-ogreniyorum/
├── README.md
├── notlar.md
├── 01-temeller/
├── 02-oop-ve-koleksiyonlar/
├── 03-ilk-uygulamalar/
├── 04-arayuz/
├── 05-state-viewmodel/
├── 06-api/
└── proje-film-uygulamasi/
```

## GitHub'a Atma (ilk seferde)

```bash
git init
git add .
git commit -m "ilk commit: kotlin-ogreniyorum"
git branch -M main
git remote add origin https://github.com/KULLANICI_ADIN/kotlin-ogreniyorum.git
git push -u origin main
```

Sonraki günler:

```bash
git add .
git commit -m "hafta 1: degiskenler ve fonksiyonlar"
git push
```

Android projeleri için `.gitignore` dosyasına şunları ekle:

```
.gradle/
build/
local.properties
.idea/
*.apk
```

## İlerleme Takibi

- [ ] Hafta 1: Kotlin temelleri
- [ ] Hafta 2: OOP ve koleksiyonlar
- [ ] Hafta 3: İlk Android uygulaması
- [ ] Hafta 4: Arayüz ve navigasyon
- [ ] Hafta 5: State ve ViewModel
- [ ] Hafta 6: API bağlantısı
- [ ] Hafta 7: Proje
- [ ] Hafta 8: Android TV ve toparlama
