package Main;

import Main.KoltukVeCheckIn.RezervasyonKaydi;

/**
 * Ana sayfa yardimci islemleri (rota dogrulama ve PNR/Check-in sorgulama).
 */
public class AnaSayfa {

    public boolean rotaGecerliMi(String nereden, String nereye) {
        if (nereden == null || nereye == null) {
            return false;
        }
        String k = nereden.trim();
        String v = nereye.trim();
        return !k.isEmpty() && !v.isEmpty() && !k.equals(v);
    }

    public RezervasyonKaydi pnrSorgula(String pnrVeyaTc) {
        return KoltukVeCheckIn.pnrVeyaTcIleAra(pnrVeyaTc);
    }
}
