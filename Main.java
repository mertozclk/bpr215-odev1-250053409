public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | Mert Özçelik | 250053409");
        System.out.println("==================================================");

        // 2. Tarayıcı Geçmişi Senaryosu
        System.out.println("\n--- TARAYICI GECMISI SENARYOSU ---");
        BrowserHistory browserHistory = new BrowserHistory("https://www.alanyauniversity.edu.tr/");
        browserHistory.printState();

        // Sırayla 4 sayfa ziyaret et
        browserHistory.visit("https://sis.alanyauniversity.edu.tr/");
        browserHistory.printState();

        browserHistory.visit("https://gittibittihub.com");
        browserHistory.printState();

        browserHistory.visit("https://tiwitir.com");
        browserHistory.printState();

        browserHistory.visit("https://taklaciyasar.com");
        browserHistory.printState();

        // 2 kez geri git
        browserHistory.back();
        browserHistory.printState();

        browserHistory.back();
        browserHistory.printState();

        // 1 kez ileri git
        browserHistory.forward();
        browserHistory.printState();

        // Yeni sayfa ziyaret et  forwardStack temizlenir
        browserHistory.visit("https://wikipedia.org");
        browserHistory.printState();

        // Geri gidilemeyene kadar back() çağır
        while (browserHistory.back()) {
            browserHistory.printState();
        }

        // Geçersiz adres testi
        try {
            browserHistory.visit("http://guvensiz-site.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Hata yakalandi: " + e.getMessage());
        }
        browserHistory.printState();

        // İndirme Yöneticisi Senaryosu (9 dosya, ilk harfleri farklı: A-I)
        System.out.println("\n--- INDIRME YONETICISI SENARYOSU ---");
        DownloadManager downloadManager = new DownloadManager();
        downloadManager.printState();

        //  indirme ekle 5. eklemede kapasite 8 olcak
        downloadManager.add(new Download("yaşarın şifreleri.pdf", 12));
        downloadManager.printState();

        downloadManager.add(new Download("erayın cvsi.docx", 8));
        downloadManager.printState();

        downloadManager.add(new Download("ramazanın turuncu sacı.png", 15));
        downloadManager.printState();

        downloadManager.add(new Download("145 sayfa ders notu.pdf", 20));
        downloadManager.printState();

        downloadManager.add(new Download("yasartuvalettedegisikseyleryapiyor.mp4", 150));
        downloadManager.printState();

        downloadManager.add(new Download("elektrikfaturasi.pdf", 5));
        downloadManager.printState();

        // 3 indirme işle
        downloadManager.processNext();
        downloadManager.printState();

        downloadManager.processNext();
        downloadManager.printState();

        downloadManager.processNext();
        downloadManager.printState();

        // 3 indirme daha ekle (başa dönme / wrap-around durumu)
        downloadManager.add(new Download("yasar.zip", 45));
        downloadManager.printState();

        downloadManager.add(new Download("kulik.json", 18));
        downloadManager.printState();

        downloadManager.add(new Download("virusdegil.exe", 90));
        downloadManager.printState();

        // Kalanların hepsini işle (toplam 6 dosya kaldı)
        while (downloadManager.getPendingMb() > 0) {
            downloadManager.processNext();
            downloadManager.printState();
        }

        // Boş kuyrukta bir kez daha processNext() çağır
        downloadManager.processNext();
        downloadManager.printState();
    }
}