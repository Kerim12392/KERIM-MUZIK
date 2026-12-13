# KERİM MÜZİK v2

## Bu sürümde eklenen/iyileştirilenler
- Android WebView uygulama kabuğu, mor arayüz.
- Telefonda seçilen ses dosyasını IndexedDB'de saklama ve uygulama içinden çalma.
- Katalog kaydı: şarkı adı, sanatçı ve doğrudan HTTPS ses bağlantısı.
- Bulut dosyası doğrudan HTTPS medya bağlantısını kataloğa ekleme ve oynatmayı deneme.
- Çalma listesi oluşturma, listeye parça ekleme, listeyi çalma, parça sırasını değiştirme.
- Favoriler, kütüphane araması, karıştırma, ileri/geri.
- Tek şarkıyı tekrarlama veya belirli sayıda tekrar (1–9999).
- Kütüphane ve liste metaverisini JSON olarak dışa/içe aktarma.
- YouTube, Spotify ve Internet Archive arama bağlantıları.
- Doğrudan HTTPS medya dosyasını Music/KERIM_MUZIK klasörüne indirme.
- GitHub Actions ile debug APK derleme iş akışı.

## Henüz çalışır halde olmayan büyük entegrasyonlar
Spotify/YouTube OAuth ve playlist senkronizasyonu; Google Drive/MediaFire resmi OAuth/API bağlantısı; AI keşif modeli; tüm sanatçıları kapsayan evrensel katalog; YouTube klip oynatıcısı; arka plan medya servisi/bildirim kontrolleri; bulut dosyalarını çevrimdışı eşitleme; telif/lisans otomatik denetimi. Bunlar API erişimi, kimlik bilgileri ve ek geliştirme gerektirir. Bu prototip bunları varmış gibi göstermez.

## Sınırlamalar
- Bulut paylaşım sayfası URL'si doğrudan ses akışı olmayabilir.
- İndirme yalnızca doğrudan indirilebilir HTTPS URL'sinde çalışır.
- Yerel ses dosyaları uygulama verisinde saklanır; uygulama verisi silinirse kaybolabilir.
- JSON yedeği ses dosyalarının kendisini değil metaveriyi taşır.
- Kaynak paketi oluşturuldu; burada gerçek Android cihazında veya Gradle ortamında derleme testi yapılmadı. GitHub Actions sonucunu kontrol et.

## APK
GitHub'a yükle, Actions sekmesinde Build KERIM MUZIK APK iş akışını çalıştır. Başarılıysa KERIM-MUZIK-debug-apk artifact'ini indir.


## v3 — servis bağlantısı hazırlığı
- Bağlantılar sekmesi eklendi.
- Google/YouTube API anahtarı ayarı ve YouTube Data API herkese açık video araması eklendi.
- Spotify Client ID ayarı ve resmi geliştirici paneli bağlantısı eklendi.
- Google Drive API ve MediaFire geliştirici sayfası kısayolları eklendi.
- Spotify OAuth PKCE, YouTube private playlist OAuth, Drive OAuth ve MediaFire hesap bağlantısı bu pakette tamamlanmış değildir; gerçek kimlik bilgileri, kayıtlı redirect URI ve OAuth callback kodu gerekir.
- API anahtarını herkese açık GitHub deposuna yükleme. Google anahtarını YouTube Data API ile sınırla.
