import java.util.*;

public class SJFnp implements Runnable {
    ArrayList<Surec> liste;
    ArrayList<int[]> tablo;
    int degisim;
    String dosya;

    public SJFnp(ArrayList<Surec> liste, String dosya) {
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
        while (biten < n) {
            int idx = -1;
            int minIslem = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                Surec s = liste.get(i);
                if (s.gelis <= zaman && s.kalan > 0 && s.islem < minIslem) {
                    minIslem = s.islem;
                    idx = i;
                }
            }
            if (idx == -1) {
                int minGelis = Integer.MAX_VALUE;
                for (Surec s : liste) {
                    if (s.kalan > 0 && s.gelis < minGelis)
                        minGelis = s.gelis;
                }
                tablo.add(new int[] { zaman, minGelis, -1 });
                if (!onceki.equals("IDLE") && !onceki.isEmpty())
                    degisim++;
                onceki = "IDLE";
                zaman = minGelis;
            } else {
                Surec s = liste.get(idx);
                s.bas = zaman;
                int bas = zaman;
                zaman += s.islem;
                s.bit = zaman;
                s.kalan = 0;
                tablo.add(new int[] { bas, zaman, idx });
                if (!onceki.equals(s.id))
                    degisim++;
                onceki = s.id;
                biten++;
            }
        }
        Yaz.yaz(liste, tablo, degisim, dosya, "SJF_NonPreemptive");
    }
}
