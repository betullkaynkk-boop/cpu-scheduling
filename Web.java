import java.io.*;
import java.util.*;

public class Web {
    public static void olustur(String dosya) {
        try {
            String base = dosya.replace(".csv", "").replace(".txt", "");
            PrintWriter pw = new PrintWriter("sonuc/rapor_" + base + ".html");
            pw.println("<!DOCTYPE html>");
            pw.println("<html><head><meta charset='UTF-8'><title>CPU Zamanlama Raporu</title>");
            pw.println("<style>");
            pw.println("body{font-family:Arial;margin:20px;background:#1a1a2e;color:#eee}");
            pw.println("h1{color:#00d4ff;text-align:center}");
            pw.println("h2{color:#ff6b6b;border-bottom:2px solid #ff6b6b;padding-bottom:5px}");
            pw.println(
                    ".box{background:#16213e;padding:20px;margin:20px 0;border-radius:10px;box-shadow:0 0 20px rgba(0,212,255,0.3)}");
            pw.println("table{width:100%;border-collapse:collapse;margin:10px 0}");
            pw.println("th,td{padding:10px;text-align:center;border:1px solid #0f3460}");
            pw.println("th{background:#0f3460;color:#00d4ff}");
            pw.println("tr:nth-child(even){background:#1f4068}");
            pw.println(".tab{display:flex;gap:10px;margin-bottom:20px;flex-wrap:wrap}");
            pw.println(
                    ".tab button{padding:10px 20px;background:#0f3460;color:#fff;border:none;cursor:pointer;border-radius:5px;transition:0.3s}");
            pw.println(".tab button:hover,.tab button.active{background:#00d4ff;color:#000}");
            pw.println(".content{display:none}.content.active{display:block}");
            pw.println("pre{background:#0f3460;padding:15px;border-radius:5px;overflow-x:auto}");
            pw.println(
                    ".yorum{background:#0f3460;padding:15px;border-left:4px solid #00d4ff;margin:10px 0;border-radius:5px}");
            pw.println(".best{color:#00ff88;font-weight:bold}");
            pw.println("</style></head><body>");
            pw.println("<h1>CPU Zamanlama Algoritmalari Raporu</h1>");
            pw.println("<p style='text-align:center'>Dosya: " + dosya + "</p>");
            pw.println("<div class='tab'>");
            String[] algos = { "FCFS", "SJF_Preemptive", "SJF_NonPreemptive", "RoundRobin", "Priority_Preemptive",
                    "Priority_NonPreemptive" };
            for (int i = 0; i < algos.length; i++) {
                String cls = i == 0 ? " class='active'" : "";
                pw.println("<button onclick=\"showTab('" + algos[i] + "')\"" + cls + ">" + algos[i] + "</button>");
            }
            pw.println("</div>");
            for (String algo : algos) {
                String cls = algo.equals("FCFS") ? " active" : "";
                pw.println("<div id='" + algo + "' class='content box" + cls + "'>");
                pw.println("<h2>" + algo + "</h2>");
                pw.println("<pre>");
                try {
                    BufferedReader br = new BufferedReader(new FileReader("sonuc/" + algo + "_" + base + ".txt"));
                    String line;
                    while ((line = br.readLine()) != null) {
                        pw.println(line);
                    }
                    br.close();
                } catch (Exception e) {
                    pw.println("Dosya okunamadi");
                }
                pw.println("</pre></div>");
            }
            pw.println("<div class='box'><h2>Karsilastirma Tablosu</h2><table>");
            pw.println(
                    "<tr><th>Algoritma</th><th>Max Bekleme</th><th>Ort Bekleme</th><th>Max Tamamlanma</th><th>Ort Tamamlanma</th><th>Baglam Degistirme</th></tr>");
            double[][] m = new double[6][5];
            int[][] tp = new int[6][4];
            double[] verim = new double[6];
            for (int a = 0; a < algos.length; a++) {
                try {
                    BufferedReader br = new BufferedReader(new FileReader("sonuc/" + algos[a] + "_" + base + ".txt"));
                    String line;
                    int tpIdx = 0;
                    while ((line = br.readLine()) != null) {
                        if (line.startsWith("Maksimum Bekleme"))
                            m[a][0] = Integer.parseInt(line.split(":")[1].trim());
                        if (line.startsWith("Ortalama Bekleme"))
                            m[a][1] = Double.parseDouble(line.split(":")[1].trim().replace(",", "."));
                        if (line.startsWith("Maksimum Tamamlanma"))
                            m[a][2] = Integer.parseInt(line.split(":")[1].trim());
                        if (line.startsWith("Ortalama Tamamlanma"))
                            m[a][3] = Double.parseDouble(line.split(":")[1].trim().replace(",", "."));
                        if (line.startsWith("Toplam Baglam"))
                            m[a][4] = Integer.parseInt(line.split(":")[1].trim());
                        if (line.contains("T=") && line.contains("surec")) {
                            String[] parts = line.split(":");
                            tp[a][tpIdx++] = Integer.parseInt(parts[1].trim().split(" ")[0]);
                        }
                        if (line.startsWith("CPU Verim"))
                            verim[a] = Double.parseDouble(line.split("%")[1].trim().replace(",", "."));
                    }
                    br.close();
                } catch (Exception e) {
                }
            }
            int bestW = 0, bestT = 0, bestC = 0, worstW = 0, worstC = 0;
            for (int a = 1; a < 6; a++) {
                if (m[a][1] < m[bestW][1])
                    bestW = a;
                if (m[a][3] < m[bestT][3])
                    bestT = a;
                if (m[a][4] < m[bestC][4])
                    bestC = a;
                if (m[a][1] > m[worstW][1])
                    worstW = a;
                if (m[a][4] > m[worstC][4])
                    worstC = a;
            }
            for (int a = 0; a < algos.length; a++) {
                String w = a == bestW ? " class='best'" : "";
                String t = a == bestT ? " class='best'" : "";
                String c = a == bestC ? " class='best'" : "";
                pw.println("<tr><td>" + algos[a] + "</td><td>" + (int) m[a][0] + "</td><td" + w + ">"
                        + String.format("%.2f", m[a][1]) + "</td><td>" + (int) m[a][2] + "</td><td" + t + ">"
                        + String.format("%.2f", m[a][3]) + "</td><td" + c + ">" + (int) m[a][4] + "</td></tr>");
            }
            pw.println("</table>");
            pw.println("<h2>Yorum ve Degerlendirme</h2>");
            pw.println("<div class='yorum'><b>Bekleme Suresi Analizi:</b><br>");
            pw.println("En dusuk ortalama bekleme suresi <b>" + algos[bestW] + "</b> algoritmasinda ("
                    + String.format("%.2f", m[bestW][1]) + " birim) gozlemlenmistir. ");
            pw.println("En yuksek ortalama bekleme suresi ise <b>" + algos[worstW] + "</b> algoritmasinda ("
                    + String.format("%.2f", m[worstW][1]) + " birim) olmustur. ");
            pw.println("Bu fark " + String.format("%.2f", m[worstW][1] - m[bestW][1]) + " birimdir. ");
            if (bestW == 1 || bestW == 2) {
                pw.println("SJF algoritmalari kisa sureclere oncelik verdigi icin bekleme suresini minimize eder.");
            } else if (bestW == 0) {
                pw.println(
                        "FCFS algoritmasinda surecler gelis sirasina gore calistirilir, bu durumda bekleme suresi dusuk kalmistir.");
            }
            pw.println("</div>");
            pw.println("<div class='yorum'><b>Tamamlanma Suresi Analizi:</b><br>");
            pw.println("En dusuk ortalama tamamlanma suresi <b>" + algos[bestT] + "</b> algoritmasinda ("
                    + String.format("%.2f", m[bestT][3]) + " birim) elde edilmistir. ");
            pw.println("Tamamlanma suresi = Bitis zamani - Gelis zamani formuluyle hesaplanir. ");
            pw.println("FCFS'in tamamlanma suresi " + String.format("%.2f", m[0][3]) + " iken, SJF_Preemptive'in "
                    + String.format("%.2f", m[1][3]) + " olmasi preemptive algoritmalarin avantajini gosterir.");
            pw.println("</div>");
            pw.println("<div class='yorum'><b>Throughput Analizi:</b><br>");
            pw.println("T=50 birimde en fazla surec tamamlayan algoritma: ");
            int maxTp50 = 0, maxTp50Idx = 0;
            for (int a = 0; a < 6; a++) {
                if (tp[a][0] > maxTp50) {
                    maxTp50 = tp[a][0];
                    maxTp50Idx = a;
                }
            }
            pw.println("<b>" + algos[maxTp50Idx] + "</b> (" + maxTp50 + " surec). ");
            pw.println("T=200 birimde tamamlanan surec sayilari: ");
            for (int a = 0; a < 6; a++) {
                pw.println(algos[a] + "=" + tp[a][3] + " ");
            }
            pw.println(
                    "<br>SJF algoritmalari genellikle daha yuksek throughput saglar cunku kisa surecleri once tamamlar.");
            pw.println("</div>");
            pw.println("<div class='yorum'><b>CPU Verimliligi Analizi:</b><br>");
            pw.println(
                    "Tum algoritmalarin CPU verimliligi yaklasik aynidir (%" + String.format("%.2f", verim[0]) + "). ");
            pw.println("Bunun nedeni tum sureclerin ayni toplam islem suresine sahip olmasidir. ");
            pw.println(
                    "Baglam degistirme suresi (0.001 birim) cok kucuk oldugu icin CPU verimliligini belirgin olarak etkilememektedir.");
            pw.println("</div>");
            pw.println("<div class='yorum'><b>Baglam Degistirme Analizi:</b><br>");
            pw.println("En az baglam degistirme <b>" + algos[bestC] + "</b> algoritmasinda (" + (int) m[bestC][4]
                    + " degisim) gozlemlenmistir. ");
            pw.println("En fazla baglam degistirme <b>" + algos[worstC] + "</b> algoritmasinda (" + (int) m[worstC][4]
                    + " degisim) olmustur. ");
            pw.println(
                    "Round Robin algoritmasinda quantum suresi dolunca surec degistirildigi icin baglam degisimi yuksektir. ");
            pw.println(
                    "Non-Preemptive algoritmalarda surec tamamlanana kadar kesinti olmaz, bu nedenle baglam degisimi daha azdir.");
            pw.println("</div>");
            pw.println("<div class='yorum'><b>Genel Degerlendirme:</b><br>");
            pw.println("Bu veri seti icin en iyi performans gosteren algoritma <b>" + algos[bestW]
                    + "</b> olarak degerlendirilebilir ");
            pw.println("(En dusuk ortalama bekleme: " + String.format("%.2f", m[bestW][1]) + ", Ortalama tamamlanma: "
                    + String.format("%.2f", m[bestW][3]) + ").<br><br>");
            pw.println("Algoritma secimleri:<br>");
            pw.println("- <b>FCFS:</b> Basit, adil, implement edilmesi kolay. Convoy etkisi dezavantaji var.<br>");
            pw.println("- <b>SJF:</b> Optimal ortalama bekleme suresi. Starvation riski var.<br>");
            pw.println(
                    "- <b>Priority:</b> Onemli sureclere oncelik. Dusuk oncelikli surecler acliktan etkilenebilir.<br>");
            pw.println("- <b>Round Robin:</b> Time-sharing sistemler icin ideal. Quantum degeri kritik.<br>");
            pw.println("Secim, sistem gereksinimlerine gore yapilmalidir.");
            pw.println("</div></div>");
            pw.println("<script>");
            pw.println("function showTab(id){");
            pw.println("document.querySelectorAll('.content').forEach(c=>c.classList.remove('active'));");
            pw.println("document.querySelectorAll('.tab button').forEach(b=>b.classList.remove('active'));");
            pw.println("document.getElementById(id).classList.add('active');");
            pw.println("event.target.classList.add('active');}");
            pw.println("</script></body></html>");
            pw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
