import java.util.Scanner;
public class TakipUygulamasiA {

    static class Icerik {
        String tip;       // Film veya Dizi
        String ad;        // İçerik adı
        String ilerleme;  // Örn: 2-3 (sezon-bölüm) veya Bitti
        String durum;     // İzleniyor, Bitti, Beklemede
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int KAPASITE = 50;
        Icerik[] kayitlar = new Icerik[KAPASITE];
        int kayitSayisi = 0;

        boolean calisiyor = true;
        while (calisiyor) {
            System.out.println("\n=== DİZİ / FİLM TAKİP ===");
            System.out.println("1 - Kayıt Ekle");
            System.out.println("2 - Kayıtları Listele");
            System.out.println("3 - Ada Göre Ara");
            System.out.println("0 - Çıkış");
            System.out.print("Seçim: ");

            String secimSatiri = scanner.nextLine().trim();
            int secim;
            try {
                secim = Integer.parseInt(secimSatiri);
            } catch (NumberFormatException e) {
                System.out.println("Hata: Lütfen sadece sayı girin.");
                continue;
            }

            switch (secim) {
                case 1:
                    if (kayitSayisi >= KAPASITE) {
                        System.out.println("Uyarı: Kayıt kapasitesi dolu (" + KAPASITE + ").");
                        break;
                    }

                    System.out.print("Tip (Film/Dizi);");
                    String tip = scanner.nextLine().trim();

                    System.out.print("Ad: ");
                    String ad = scanner.nextLine().trim();

                    System.out.print("İlerleme: (örn. 2 (szn)-3 (blm) veya Bitti): ");
                    String ilerleme = scanner.nextLine().trim();

                    System.out.print("Durum: (Beklemede/İzleniyor/Bitti): ");
                    String durum = scanner.nextLine().trim();

                    if (tip.isEmpty() || ad.isEmpty() || ilerleme.isEmpty() || durum.isEmpty()) {
                        System.out.println("Hata: Tüm alanlar zorunludur, kayıt eklenmedi.");
                        break;
                    }

                    Icerik yeni = new Icerik();
                    yeni.tip = tip;
                    yeni.ad = ad;
                    yeni.ilerleme = ilerleme;
                    yeni.durum = durum;

                    kayitlar[kayitSayisi] = yeni;
                    kayitSayisi++;
                    System.out.println("Kayıt eklendi.");
                    break;

                case 2:
                    if (kayitSayisi == 0) {
                        System.out.println("Henüz kayıt yok.");
                        break;
                    }

                    System.out.println("\n--- KAYIT LİSTESİ");
                    for (int i = 0; i < kayitSayisi; i++) {
                        Icerik k = kayitlar[i];
                        System.out.println((i + 1) + ". [" + k.tip + "] " + k.ad + " | İlerleme: "
                                + k.ilerleme + " | Durum: " + k.durum);
                    }
                    break;

                case 3:
                    if (kayitSayisi == 0) {
                        System.out.println("Arama yapılacak kayıt yok.");
                        break;
                    }

                    System.out.println("Aranacak ad: ");
                    String aranan = scanner.nextLine().trim().toLowerCase();

                    if (aranan.isEmpty()) {
                        System.out.println("Hata: Arama metni boş olamaz.");
                        break;
                    }

                    boolean bulundu = false;
                    for (int i = 0; i < kayitSayisi; i++) {
                        if (kayitlar[i].ad.toLowerCase().contains(aranan)) {
                            Icerik k = kayitlar[i];
                            System.out.println("Bulundu: [" + k.tip + "] " + k.ad + " | İlerleme: "
                                    + k.ilerleme + " | Durum: " + k.durum);
                            bulundu = true;
                        }
                    }

                    if (!bulundu) {
                        System.out.println("Eşleşen kayıt bulunamadı.");
                    }
                    break;

                case 0:
                    System.out.println("Çıkış yapılıyor. Görüşürüz!");
                    calisiyor = false;
                    break;

                default:
                    System.out.println("Geçersiz seçim. 0-3 arasında bir değer girin.");
                    break;
            }
        }

        scanner.close();
    }
}