import java.io.*;
import java.util.*;

public class Yaz {
    public static void yaz(ArrayList<Surec> liste, ArrayList<int[]> tablo, int degisim, String dosya, String algo) {
        try {
            File f = new File("sonuc");
            if (!f.exists())
                f.mkdir();
            PrintWriter pw = new PrintWriter(
                    "sonuc/" + algo + "_" + dosya.replace(".csv", "").replace(".txt", "") + ".txt");
            pw.println("ZAMAN TABLOSU:");
            for (int[] t : tablo) {
                if (t[2] == -1) {
                    pw.println("[ " + t[0] + " ] -- IDLE -- [ " + t[1] + " ]");
                } else {
                    pw.println("[ " + t[0] + " ] -- " + liste.get(t[2]).id + " -- [ " + t[1] + " ]");
                }
            }
            pw.println();
            int maxBekle = 0;
            int topBekle = 0;
            int maxTam = 0;
            int topTam = 0;
            int n = liste.size();
            for (Surec s : liste) {
                int tam = s.bit - s.gelis;
                int bekle = tam - s.islem;
                if (bekle > maxBekle)
                    maxBekle = bekle;
                topBekle += bekle;
                if (tam > maxTam)
                    maxTam = tam;
                topTam += tam;
            }
            double ortBekle = (double) topBekle / n;
            double ortTam = (double) topTam / n;
            int sonZaman = 0;
            for (Surec s : liste) {
                if (s.bit > sonZaman)
                    sonZaman = s.bit;
            }
            int[] tp = { 50, 100, 150, 200 };
            pw.println("METRIKLER:");
            pw.println("Maksimum Bekleme Suresi: " + maxBekle);
            pw.println("Ortalama Bekleme Suresi: " + String.format("%.2f", ortBekle));
            pw.println("Maksimum Tamamlanma Suresi: " + maxTam);
            pw.println("Ortalama Tamamlanma Suresi: " + String.format("%.2f", ortTam));
            pw.println();
            pw.println("Throughput:");
            for (int t : tp) {
                int say = 0;
                for (Surec s : liste) {
                    if (s.bit <= t)
                        say++;
                }
                pw.println("  T=" + t + ": " + say + " surec");
            }
            pw.println();
            int topIslem = 0;
            for (Surec s : liste)
                topIslem += s.islem;
            double verim = (double) topIslem / (sonZaman + degisim * 0.001) * 100;
            pw.println("CPU Verimliligi: %" + String.format("%.2f", verim));
            pw.println("Toplam Baglam Degistirme: " + degisim);
            pw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
