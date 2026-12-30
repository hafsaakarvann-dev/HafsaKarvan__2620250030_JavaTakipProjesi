import java.util.Scanner;

public class TakipUygulamasiB {

    static class Icerik {
        String tip;      // Film veya Dizi
        String ad;       // İçerik Adı
        String ilerleme; // Örn: 2-3 (sezon-bölüm) veya 120 dk
        String durum;    // İzleniyor, Bitti, Beklemede
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int KAPASITE = 50;
        Icerik[] kayitlar = new Icerik[KAPASITE];
        int kayitSayisi = 0;

        boolean calisiyor = true;
        while (calisiyor) {
            System.out.println("\n=== DİZİ / FİLM TAKİP (B) ===");
            System.out.println("1 - Kayıt Ekle");
            System.out.println("2 - Kayıtları Listele");
            System.out.println("3 - Ada Göre Ara");
            System.out.println("4 - Duruma Göre Filtrele");
            System.out.println("5 - Kayıt Sil");
            System.out.println("0 - Çıkış");
            System.out.print("Seçim: ");

            String secim = scanner.nextLine().trim();

            switch (secim) {
                case "1":
                    if (kayitSayisi >= KAPASITE) {
                        System.out.println("Kapasite dolu.");
                        break;
                    }
                    Icerik yeni = new Icerik();
                    System.out.print("Tip (Film/Dizi): ");
                    yeni.tip = scanner.nextLine().trim();
                    System.out.print("Ad: ");
                    yeni.ad = scanner.nextLine().trim();
                    System.out.print("İlerleme: ");
                    yeni.ilerleme = scanner.nextLine().trim();
                    System.out.print("Durum (İzleniyor/Bitti/Beklemede): ");
                    yeni.durum = scanner.nextLine().trim();

                    kayitlar[kayitSayisi] = yeni;
                    kayitSayisi++;
                    System.out.println("Kayıt eklendi.");
                    break;

                case "2":
                    if (kayitSayisi == 0) {
                        System.out.println("Henüz kayıt yok.");
                    } else {
                        for (int i = 0; i < kayitSayisi; i++) {
                            Icerik k = kayitlar[i];
                            System.out.println((i + 1) + ") [" + k.tip + "] " + k.ad +
                                    " - " + k.ilerleme + " (" + k.durum + ")");
                        }
                    }
                    break;

                case "3":
                    System.out.print("Aranacak ad: ");
                    String aranan = scanner.nextLine().trim().toLowerCase();
                    boolean bulundu = false;
                    for (int i = 0; i < kayitSayisi; i++) {
                        Icerik k = kayitlar[i];
                        if (k.ad.toLowerCase().contains(aranan)) {
                            System.out.println((i + 1) + ") [" + k.tip + "] " + k.ad +
                                    " - " + k.ilerleme + " (" + k.durum + ")");
                            bulundu = true;
                        }
                    }
                    if (!bulundu) {
                        System.out.println("Eşleşen kayıt bulunamadı.");
                    }
                    break;

                case "4":
                    System.out.print("Filtrelenecek durum (İzleniyor/Bitti/Beklemede): ");
                    String filtre = scanner.nextLine().trim().toLowerCase();
                    boolean var = false;
                    for (int i = 0; i < kayitSayisi; i++) {
                        Icerik k = kayitlar[i];
                        if (k.durum.toLowerCase().equals(filtre)) {
                            System.out.println((i + 1) + ") [" + k.tip + "] " + k.ad +
                                    " - " + k.ilerleme + " (" + k.durum + ")");
                            var = true;
                        }
                    }
                    if (!var) {
                        System.out.println("Bu durumda kayıt yok.");
                    }
                    break;

                case "5":
                    if (kayitSayisi == 0) {
                        System.out.println("Silinecek kayıt yok.");
                    } else {
                        for (int i = 0; i < kayitSayisi; i++) {
                            Icerik k = kayitlar[i];
                            System.out.println((i + 1) + ") [" + k.tip + "] " + k.ad +
                                    " - " + k.ilerleme + " (" + k.durum + ")");
                        }
                        System.out.print("Silinecek kayıt no: ");
                        String giris = scanner.nextLine().trim();
                        int no;
                        try {
                            no = Integer.parseInt(giris);
                        } catch (NumberFormatException e) {
                            System.out.println("Geçerli bir sayı gir.");
                            break;
                        }
                        if (no < 1 || no > kayitSayisi) {
                            System.out.println("Geçersiz numara.");
                        } else {
                            int index = no - 1;
                            String silinenAd = kayitlar[index].ad;
                            for (int i = index; i < kayitSayisi - 1; i++) {
                                kayitlar[i] = kayitlar[i + 1];
                            }
                            kayitlar[kayitSayisi - 1] = null;
                            kayitSayisi--;
                            System.out.println("Silindi: " + silinenAd);
                        }
                    }
                    break;

                case "0":
                    System.out.println("Çıkış yapılıyor.");
                    calisiyor = false;
                    break;

                default:
                    System.out.println("Geçersiz seçim (0-5 arası gir).");
                    break;
            }
        }
        scanner.close();
    }
}