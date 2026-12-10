package Main;

public class UcusSecim {

    public int toplamHesap(int fiyat, boolean businessSeciliMi) {
        if (businessSeciliMi) {
            return fiyat + 1000;
        }
        return fiyat;
    }

    public int toplamHesap(int fiyat, boolean businessSeciliMi, int yolcuSayisi) {
        int adet = Math.max(1, yolcuSayisi);
        return toplamHesap(fiyat, businessSeciliMi) * adet;
    }

    public int yolcuSayisiniCoz(String yolcuSinifi) {
        if (yolcuSinifi != null && yolcuSinifi.trim().startsWith("2")) {
            return 2;
        }
        return 1;
    }

    public String ustBilgiMetniOlustur(
            String nereden,
            String nereye,
            String tarih,
            String yolcuSinifi,
            boolean businessSeciliMi,
            String seciliSefer,
            String kalkisSaat,
            String varisSaat
    ) {
        String sinif = businessSeciliMi ? "Business" : "Ekonomi";
        String rota = (nereden == null || nereden.isBlank() || nereye == null || nereye.isBlank())
                ? "Rota Seçilmedi"
                : nereden.trim() + " -> " + nereye.trim();

        String ozet = rota;

        if (tarih != null && !tarih.isBlank()) {
            ozet += " | " + tarih.trim();
        }
        if (yolcuSinifi != null && !yolcuSinifi.isBlank()) {
            ozet += " | " + yolcuSinifi.trim();
        }
        ozet += " (Aktif: " + sinif + ")";

        if (seciliSefer != null && !seciliSefer.isBlank()) {
            ozet += " | Seçili: " + seciliSefer.trim();
            if (kalkisSaat != null && varisSaat != null && !kalkisSaat.isBlank() && !varisSaat.isBlank()) {
                ozet += " (" + kalkisSaat.trim() + "-" + varisSaat.trim() + ")";
            }
        }

        return ozet;
    }
}
