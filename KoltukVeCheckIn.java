package Main;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Koltuk durumu, check-in tercihleri ve PNR/TC bazli rezervasyon kayitlarini yonetir.
 */
public class KoltukVeCheckIn {

    private static final String PNR_KARAKTERLER = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final SecureRandom RASTGELE = new SecureRandom();

    public static class RezervasyonKaydi {
        private final String pnr;
        private final String ad;
        private final String soyad;
        private final String tc;
        private final String seferNo;
        private final String rota;
        private final String tarih;
        private final String saatBilgisi;
        private final String sinif;
        private final String koltukNo;
        private final String bagajSecimi;
        private final String iletisim;
        private boolean checkInYapildi;
        private final int toplamTutar;
        private final String odemeDurumu;

        public RezervasyonKaydi(
                String pnr,
                String ad,
                String soyad,
                String tc,
                String seferNo,
                String rota,
                String tarih,
                String sinif,
                String koltukNo,
                String bagajSecimi,
                String iletisim,
                boolean checkInYapildi,
                int toplamTutar,
                String odemeDurumu
        ) {
            this(pnr, ad, soyad, tc, seferNo, rota, tarih, "-", sinif, koltukNo, bagajSecimi, iletisim, checkInYapildi, toplamTutar, odemeDurumu);
        }

        public RezervasyonKaydi(
                String pnr,
                String ad,
                String soyad,
                String tc,
                String seferNo,
                String rota,
                String tarih,
                String saatBilgisi,
                String sinif,
                String koltukNo,
                String bagajSecimi,
                String iletisim,
                boolean checkInYapildi,
                int toplamTutar,
                String odemeDurumu
        ) {
            this.pnr = pnr;
            this.ad = ad;
            this.soyad = soyad;
            this.tc = tc;
            this.seferNo = seferNo;
            this.rota = rota;
            this.tarih = tarih;
            this.saatBilgisi = (saatBilgisi == null || saatBilgisi.isBlank()) ? "-" : saatBilgisi.trim();
            this.sinif = sinif;
            this.koltukNo = koltukNo;
            this.bagajSecimi = bagajSecimi;
            this.iletisim = iletisim;
            this.checkInYapildi = checkInYapildi;
            this.toplamTutar = toplamTutar;
            this.odemeDurumu = odemeDurumu;
        }

        public String getPnr() {
            return pnr;
        }

        public String getAd() {
            return ad;
        }

        public String getSoyad() {
            return soyad;
        }

        public String getTc() {
            return tc;
        }

        public String getSeferNo() {
            return seferNo;
        }

        public String getRota() {
            return rota;
        }

        public String getTarih() {
            return tarih;
        }

        public String getSaatBilgisi() {
            return saatBilgisi;
        }

        public String getSinif() {
            return sinif;
        }

        public String getKoltukNo() {
            return koltukNo;
        }

        public String getBagajSecimi() {
            return bagajSecimi;
        }

        public String getIletisim() {
            return iletisim;
        }

        public boolean isCheckInYapildi() {
            return checkInYapildi;
        }

        public void setCheckInYapildi(boolean checkInYapildi) {
            this.checkInYapildi = checkInYapildi;
        }

        public int getToplamTutar() {
            return toplamTutar;
        }

        public String getOdemeDurumu() {
            return odemeDurumu;
        }

        public String bilgiMetniOlustur() {
            String checkInMetni = checkInYapildi
                    ? "Check-in Tamamlandı (Biniş Kartı Hazır)"
                    : "Check-in Bekliyor";
            String iletisimMetni = (iletisim == null || iletisim.isBlank()) ? "-" : iletisim.trim();

            return "FELEK JET - PNR & CHECK-IN BİLGİLERİ\n"
                    + "----------------------------------------\n"
                    + "PNR Kodu      : " + pnr + "\n"
                    + "Yolcu         : " + ad + " " + soyad + "\n"
                    + "TC Kimlik No  : " + tc + "\n"
                    + "İletişim      : " + iletisimMetni + "\n"
                    + "Sefer No      : " + seferNo + "\n"
                    + "Rota          : " + rota + "\n"
                    + "Tarih / Saat  : " + tarih + " (" + saatBilgisi + ")\n"
                    + "Sınıf         : " + sinif + "\n"
                    + "Koltuk No     : " + koltukNo + "\n"
                    + "Bagaj Hakkı   : " + bagajSecimi + "\n"
                    + "Check-in      : " + checkInMetni + "\n"
                    + "Toplam Tutar  : " + toplamTutar + " TL\n"
                    + "Ödeme Durumu  : " + odemeDurumu;
        }
    }

    private static final Map<String, Set<String>> DOLU_KOLTUKLAR = new HashMap<>();
    private static final Map<String, RezervasyonKaydi> REZERVASYONLAR = new LinkedHashMap<>();

    static {
        // Varsayilan dolu koltuklar
        varsayilanDoluKoltukEkle("FJ-101", "1B");
        varsayilanDoluKoltukEkle("FJ-101", "2C");
        varsayilanDoluKoltukEkle("FJ-102", "1A");
        varsayilanDoluKoltukEkle("FJ-102", "2D");
        varsayilanDoluKoltukEkle("FJ-102", "3B");
        varsayilanDoluKoltukEkle("FJ-103", "1D");
        varsayilanDoluKoltukEkle("FJ-103", "3A");
        varsayilanDoluKoltukEkle("FJ-104", "2A");
        varsayilanDoluKoltukEkle("FJ-104", "3C");

        // Giris ekranindan hemen test edilebilmesi icin ornek kayitlar
        ornekKayitEkle(new RezervasyonKaydi(
                "FJ1001",
                "Ahmet",
                "Yılmaz",
                "12345678901",
                "FJ-101",
                "Kocaeli -> Ağrı",
                "05.05.2026",
                "08:30 - 09:45",
                "Ekonomi",
                "1B",
                "Kabin Bagajı (8 kg) - Ücretsiz",
                "0555 111 22 33",
                true,
                2300,
                "Ödendi"
        ));

        ornekKayitEkle(new RezervasyonKaydi(
                "FJ1002",
                "Ayşe",
                "Demir",
                "98765432109",
                "FJ-102",
                "Ankara -> İzmir",
                "06.08.2026",
                "12:15 - 13:50",
                "Business",
                "1A",
                "+15 kg Ek Bagaj (+250 TL)",
                "ayse@felekjet.com",
                false,
                3250,
                "Ödendi"
        ));
    }

    private static void varsayilanDoluKoltukEkle(String seferNo, String koltuk) {
        DOLU_KOLTUKLAR.computeIfAbsent(seferNo, k -> new HashSet<>()).add(koltuk);
    }

    private static void ornekKayitEkle(RezervasyonKaydi kayit) {
        REZERVASYONLAR.put(kayit.getPnr(), kayit);
    }

    private static String seferTarihAnahtari(String seferNo, String tarih) {
        String s = seferNo == null ? "" : seferNo.trim();
        String t = tarih == null ? "" : tarih.trim();
        return s + "|" + t;
    }

    public boolean koltukDoluMu(String seferNo, String tarih, String koltukKodu) {
        if (koltukKodu == null) {
            return false;
        }
        String kod = koltukKodu.trim().toUpperCase();
        Set<String> temelDolu = DOLU_KOLTUKLAR.get(seferNo == null ? "" : seferNo.trim());
        if (temelDolu != null && temelDolu.contains(kod)) {
            return true;
        }
        Set<String> tariheOzelDolu = DOLU_KOLTUKLAR.get(seferTarihAnahtari(seferNo, tarih));
        return tariheOzelDolu != null && tariheOzelDolu.contains(kod);
    }

    public static void koltuguDoldur(String seferNo, String tarih, String koltukKodu) {
        if (koltukKodu == null || koltukKodu.isBlank()) {
            return;
        }
        String anahtar = seferTarihAnahtari(seferNo, tarih);
        DOLU_KOLTUKLAR.computeIfAbsent(anahtar, k -> new HashSet<>()).add(koltukKodu.trim().toUpperCase());
    }

    public static int bagajEkUcreti(String bagajSecimi) {
        if (bagajSecimi == null) {
            return 0;
        }
        if (bagajSecimi.contains("+15 kg")) {
            return 250;
        }
        if (bagajSecimi.contains("+25 kg")) {
            return 450;
        }
        return 0;
    }

    /**
     * Benzersiz 6 haneli alfanumerik PNR kodu uretir (Orn: FJ8K4M).
     */
    public static synchronized String yeniPnrOlustur() {
        String pnr;
        do {
            StringBuilder sb = new StringBuilder("FJ");
            for (int i = 0; i < 4; i++) {
                sb.append(PNR_KARAKTERLER.charAt(RASTGELE.nextInt(PNR_KARAKTERLER.length())));
            }
            pnr = sb.toString();
        } while (REZERVASYONLAR.containsKey(pnr));
        return pnr;
    }

    public static RezervasyonKaydi rezervasyonKaydet(
            String ad,
            String soyad,
            String tc,
            String seferNo,
            String rota,
            String tarih,
            String sinif,
            String koltukNo,
            String bagajSecimi,
            String iletisim,
            boolean checkInYapildi,
            int toplamTutar
    ) {
        return rezervasyonKaydet(ad, soyad, tc, seferNo, rota, tarih, "-", sinif, koltukNo, bagajSecimi, iletisim, checkInYapildi, toplamTutar);
    }

    public static synchronized RezervasyonKaydi rezervasyonKaydet(
            String ad,
            String soyad,
            String tc,
            String seferNo,
            String rota,
            String tarih,
            String saatBilgisi,
            String sinif,
            String koltukNo,
            String bagajSecimi,
            String iletisim,
            boolean checkInYapildi,
            int toplamTutar
    ) {
        String pnr = yeniPnrOlustur();
        RezervasyonKaydi kayit = new RezervasyonKaydi(
                pnr,
                ad.trim(),
                soyad.trim(),
                tc.trim(),
                seferNo.trim(),
                rota.trim(),
                tarih.trim(),
                saatBilgisi,
                sinif.trim(),
                koltukNo.trim().toUpperCase(),
                bagajSecimi,
                iletisim == null ? "" : iletisim.trim(),
                checkInYapildi,
                toplamTutar,
                "Ödendi"
        );
        REZERVASYONLAR.put(pnr, kayit);
        koltuguDoldur(seferNo, tarih, koltukNo);
        return kayit;
    }

    public static RezervasyonKaydi pnrVeyaTcIleAra(String sorgu) {
        if (sorgu == null || sorgu.isBlank()) {
            return null;
        }
        String aranan = sorgu.trim().toUpperCase();
        if (REZERVASYONLAR.containsKey(aranan)) {
            return REZERVASYONLAR.get(aranan);
        }
        // Ayni TC ile birden fazla kayit varsa en son olusturulan kaydi getir
        RezervasyonKaydi eslesen = null;
        for (RezervasyonKaydi kayit : REZERVASYONLAR.values()) {
            if (kayit.getTc().equals(sorgu.trim())) {
                eslesen = kayit;
            }
        }
        return eslesen;
    }

    public static synchronized boolean checkInTamamla(String pnr) {
        if (pnr == null || pnr.isBlank()) {
            return false;
        }
        RezervasyonKaydi kayit = REZERVASYONLAR.get(pnr.trim().toUpperCase());
        if (kayit == null) {
            return false;
        }
        kayit.setCheckInYapildi(true);
        return true;
    }

    /**
     * Sorgulama ve check-in onayi icin sik binis karti ozet paneli olusturur.
     */
    public static JPanel binisKartiPaneliOlustur(RezervasyonKaydi kayit, String altBilgiMesaji) {
        Color navy = new Color(15, 42, 74);
        Color crimson = new Color(200, 35, 51);
        Color ice = new Color(244, 247, 252);

        JPanel anaPanel = new JPanel(new BorderLayout(0, 10));
        anaPanel.setBackground(ice);
        anaPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 225), 1));
        anaPanel.setPreferredSize(new Dimension(470, altBilgiMesaji == null ? 330 : 375));

        // Ust Baslik + PNR Rozeti
        JPanel ustPanel = new JPanel(new BorderLayout(10, 0));
        ustPanel.setBackground(navy);
        ustPanel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel lblMarka = new JLabel("FELEK JET  |  BİNİŞ KARTI ÖZETİ");
        lblMarka.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblMarka.setForeground(Color.WHITE);

        JLabel lblPnr = new JLabel("PNR: " + kayit.getPnr(), SwingConstants.CENTER);
        lblPnr.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPnr.setForeground(Color.WHITE);
        lblPnr.setOpaque(true);
        lblPnr.setBackground(crimson);
        lblPnr.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        ustPanel.add(lblMarka, BorderLayout.WEST);
        ustPanel.add(lblPnr, BorderLayout.EAST);
        anaPanel.add(ustPanel, BorderLayout.NORTH);

        // Orta Bilgi Karti
        JPanel icerik = new JPanel(new GridLayout(0, 2, 12, 8));
        icerik.setBackground(Color.WHITE);
        icerik.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        String iletisimMetni = (kayit.getIletisim() == null || kayit.getIletisim().isBlank()) ? "-" : kayit.getIletisim();
        satirEkle(icerik, "Yolcu Adı Soyadı:", kayit.getAd() + " " + kayit.getSoyad());
        satirEkle(icerik, "TC Kimlik No:", kayit.getTc());
        satirEkle(icerik, "Sefer No / Sınıf:", kayit.getSeferNo() + " (" + kayit.getSinif() + ")");
        satirEkle(icerik, "Kalkış - Varış:", kayit.getRota());
        satirEkle(icerik, "Uçuş Tarihi / Saat:", kayit.getTarih() + " (" + kayit.getSaatBilgisi() + ")");
        satirEkle(icerik, "Koltuk Numarası:", kayit.getKoltukNo());
        satirEkle(icerik, "Bagaj Hakkı:", kayit.getBagajSecimi());
        satirEkle(icerik, "İletişim:", iletisimMetni);
        satirEkle(icerik, "Ödeme Durumu:", kayit.getOdemeDurumu() + " (" + kayit.getToplamTutar() + " TL)");

        anaPanel.add(icerik, BorderLayout.CENTER);

        // Alt Check-in Durum Cubugu + Opsiyonel Not
        JPanel altPanel = new JPanel(new BorderLayout(0, 6));
        altPanel.setBackground(ice);
        altPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));

        JLabel lblCheckIn = new JLabel(
                kayit.isCheckInYapildi()
                        ? "CHECK-IN DURUMU: Check-in Tamamlandı (Biniş Kartı Hazır)"
                        : "CHECK-IN DURUMU: Check-in Bekliyor",
                SwingConstants.CENTER
        );
        lblCheckIn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblCheckIn.setOpaque(true);
        if (kayit.isCheckInYapildi()) {
            lblCheckIn.setBackground(new Color(209, 231, 221));
            lblCheckIn.setForeground(new Color(15, 81, 50));
            lblCheckIn.setBorder(BorderFactory.createLineBorder(new Color(163, 207, 187)));
        } else {
            lblCheckIn.setBackground(new Color(255, 243, 205));
            lblCheckIn.setForeground(new Color(133, 100, 4));
            lblCheckIn.setBorder(BorderFactory.createLineBorder(new Color(255, 218, 121)));
        }
        lblCheckIn.setPreferredSize(new Dimension(420, 30));
        altPanel.add(lblCheckIn, BorderLayout.NORTH);

        if (altBilgiMesaji != null && !altBilgiMesaji.isBlank()) {
            JLabel lblNot = new JLabel("<html><div style='text-align:center;'>" + altBilgiMesaji + "</div></html>", SwingConstants.CENTER);
            lblNot.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            lblNot.setForeground(new Color(70, 80, 95));
            altPanel.add(lblNot, BorderLayout.CENTER);
        }

        anaPanel.add(altPanel, BorderLayout.SOUTH);
        return anaPanel;
    }

    private static void satirEkle(JPanel panel, String baslik, String deger) {
        JLabel lblBaslik = new JLabel(baslik);
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblBaslik.setForeground(new Color(15, 42, 74));

        JLabel lblDeger = new JLabel(deger);
        lblDeger.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDeger.setForeground(new Color(35, 40, 50));

        panel.add(lblBaslik);
        panel.add(lblDeger);
    }
}
