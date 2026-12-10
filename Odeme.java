/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Yakup
 */
public class Odeme {

    public String kartBilgileriniDogrula(String kartSahibi, String kartNo, String skt, String cvv) {
        if (kartSahibi == null || kartSahibi.trim().isEmpty()) {
            return "Lütfen kart üzerindeki ad soyad bilgisini giriniz.";
        }

        String temizKartNo = kartNo == null ? "" : kartNo.replaceAll("[\\s-]+", "");
        if (!temizKartNo.matches("\\d{16}")) {
            return "Kart numarası 16 haneli rakamlardan oluşmalıdır.";
        }

        String temizSkt = skt == null ? "" : skt.trim();
        if (!temizSkt.matches("(0[1-9]|1[0-2])/\\d{2}")) {
            return "Son kullanma tarihini AA/YY formatında giriniz (Örn: 12/28).";
        }

        int yil = Integer.parseInt(temizSkt.substring(3, 5));
        if (yil < 26) {
            return "Kartın son kullanma tarihi geçmiş görünüyor.";
        }

        String temizCvv = cvv == null ? "" : cvv.trim();
        if (!temizCvv.matches("\\d{3}")) {
            return "CVV güvenlik kodu 3 haneli rakamlardan oluşmalıdır.";
        }

        return null;
    }

    public String ozetHtmlOlustur(
            String seferNo,
            String rota,
            String tarih,
            String sinif,
            String koltukNo,
            String ad,
            String soyad,
            String tc,
            String iletisim,
            String bagajSecimi,
            boolean checkInYapildi
    ) {
        return ozetHtmlOlustur(seferNo, rota, tarih, "-", sinif, koltukNo, ad, soyad, tc, iletisim, bagajSecimi, checkInYapildi);
    }

    public String ozetHtmlOlustur(
            String seferNo,
            String rota,
            String tarih,
            String saatBilgisi,
            String sinif,
            String koltukNo,
            String ad,
            String soyad,
            String tc,
            String iletisim,
            String bagajSecimi,
            boolean checkInYapildi
    ) {
        String checkInDurum = checkInYapildi ? "Online Check-in Yapıldı" : "Check-in Bekliyor";
        String koltukBilgi = (koltukNo == null || koltukNo.isBlank()) ? "-" : koltukNo;
        String iletisimBilgi = (iletisim == null || iletisim.isBlank()) ? "-" : iletisim;
        String saatMetni = (saatBilgisi == null || saatBilgisi.isBlank() || "-".equals(saatBilgisi))
                ? ""
                : " (" + saatBilgisi.trim() + ")";

        return "<html><div style='line-height:1.45;'>"
                + "<b>Sefer:</b> " + seferNo + " (" + sinif + ")<br>"
                + "<b>Rota:</b> " + rota + "<br>"
                + "<b>Tarih / Saat:</b> " + tarih + saatMetni + "<br>"
                + "<b>Yolcu:</b> " + ad + " " + soyad + " (TC: " + tc + ")<br>"
                + "<b>İletişim:</b> " + iletisimBilgi + "<br>"
                + "<b>Koltuk:</b> " + koltukBilgi + "<br>"
                + "<b>Bagaj:</b> " + bagajSecimi + "<br>"
                + "<b>Check-in:</b> " + checkInDurum
                + "</div></html>";
    }
}
