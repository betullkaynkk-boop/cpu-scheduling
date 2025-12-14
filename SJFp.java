import java.util.*;

public class SJFp implements Runnable {
    ArrayList<Surec> liste;
    ArrayList<int[]> tablo;
    int degisim;
    String dosya;

    public SJFp(ArrayList<Surec> liste, String dosya) {
        this.liste = new ArrayList<>();
        for (Surec s : liste)
            this.liste.add(s.kopyala());
        this.tablo = new ArrayList<>();
        this.degisim = 0;
        this.dosya = dosya;
    }

    public void run() {
        int zaman = 0;
        int biten = 0;
        int n = liste.size();
        String onceki = "";
        int oncekiIdx = -1;
        int baslangic = 0;
        while (biten < n) {
            int idx = -1;
            int minKalan = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                Surec s = liste.get(i);
                if (s.gelis <= zaman && s.kalan > 0 && s.kalan < minKalan) {
                    minKalan = s.kalan;
                    idx = i;
                }
            }
            if (idx == -1) {
                if (oncekiIdx != -1) {
                    tablo.add(new int[] { baslangic, zaman, oncekiIdx });
                }
                int minGelis = Integer.MAX_VALUE;
                for (Surec s : liste) {
                    if (s.kalan > 0 && s.gelis < minGelis)
                        minGelis = s.gelis;
                }
                tablo.add(new int[] { zaman, minGelis, -1 });
                if (!onceki.equals("IDLE") && !onceki.isEmpty())
                    degisim++;
                onceki = "IDLE";
                oncekiIdx = -1;
                baslangic = minGelis;
                zaman = minGelis;
            } else {
                if (oncekiIdx != idx) {
                    if (oncekiIdx != -1) {
                        tablo.add(new int[] { baslangic, zaman, oncekiIdx });
                    }
                    baslangic = zaman;
                    if (!onceki.isEmpty())
                        degisim++;
                    onceki = liste.get(idx).id;
                    oncekiIdx = idx;
                }
                Surec s = liste.get(idx);
                if (s.bas == -1)
                    s.bas = zaman;
                s.kalan--;
                zaman++;
                if (s.kalan == 0) {
                    s.bit = zaman;
                    biten++;
                }
            }
        }
        if (oncekiIdx != -1) {
            tablo.add(new int[] { baslangic, zaman, oncekiIdx });
        }
        Yaz.yaz(liste, tablo, degisim, dosya, "SJF_Preemptive");
    }
}
