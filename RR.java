import java.util.*;

public class RR implements Runnable {
    ArrayList<Surec> liste;
    ArrayList<int[]> tablo;
    int degisim;
    String dosya;
    int quantum;

    public RR(ArrayList<Surec> liste, String dosya) {
        this.liste = new ArrayList<>();
        for (Surec s : liste)
            this.liste.add(s.kopyala());
        this.tablo = new ArrayList<>();
        this.degisim = 0;
        this.dosya = dosya;
        this.quantum = 2;
    }

    public void run() {
        Queue<Integer> kuyruk = new LinkedList<>();
        int zaman = 0;
        int biten = 0;
        int n = liste.size();
        boolean[] eklendi = new boolean[n];
        Collections.sort(liste, (a, b) -> a.gelis - b.gelis);
        for (int i = 0; i < n; i++) {
            if (liste.get(i).gelis <= zaman && !eklendi[i]) {
                kuyruk.add(i);
                eklendi[i] = true;
            }
        }
        String onceki = "";
        while (biten < n) {
            if (kuyruk.isEmpty()) {
                int minGelis = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    Surec s = liste.get(i);
                    if (s.kalan > 0 && s.gelis < minGelis)
                        minGelis = s.gelis;
                }
                tablo.add(new int[] { zaman, minGelis, -1 });
                if (!onceki.equals("IDLE") && !onceki.isEmpty())
                    degisim++;
                onceki = "IDLE";
                zaman = minGelis;
                for (int i = 0; i < n; i++) {
                    if (liste.get(i).gelis <= zaman && !eklendi[i] && liste.get(i).kalan > 0) {
                        kuyruk.add(i);
                        eklendi[i] = true;
                    }
                }
                continue;
            }
            int idx = kuyruk.poll();
            Surec s = liste.get(idx);
            if (s.bas == -1)
                s.bas = zaman;
            int cal = Math.min(quantum, s.kalan);
            int bas = zaman;
            zaman += cal;
            s.kalan -= cal;
            tablo.add(new int[] { bas, zaman, idx });
            if (!onceki.equals(s.id))
                degisim++;
            onceki = s.id;
            for (int i = 0; i < n; i++) {
                if (liste.get(i).gelis <= zaman && !eklendi[i] && liste.get(i).kalan > 0) {
                    kuyruk.add(i);
                    eklendi[i] = true;
                }
            }
            if (s.kalan == 0) {
                s.bit = zaman;
                biten++;
            } else {
                kuyruk.add(idx);
            }
        }
        Yaz.yaz(liste, tablo, degisim, dosya, "RoundRobin");
    }
}
