# CPU Zamanlama Algoritmalari

Bu proje isletim sistemleri dersinin odevi icin yazilmistir.

## Ne yapar?

CSV dosyasindaki surecleri 6 farkli zamanlama algoritmasiyla calistirir:
- FCFS (First Come First Served)
- SJF Preemptive
- SJF Non-Preemptive
- Round Robin
- Priority Preemptive
- Priority Non-Preemptive

## Nasil calistirilir?

1. Oncelikle derleyin:
```
javac *.java
```

2. Sonra calistirin:
```
java Main dosyaadi.csv
```

Ornek:
```
java Main case1.txt
```

## Cikti

Program sonuc klasorunde her algoritma icin ayri txt dosyasi olusturur.
Ayrica web raporu icin html dosyasi da olusturur.

## Dosyalar

- Main.java - ana program
- Surec.java - surec sinifi
- Okuyucu.java - csv okuma
- FCFS.java - fcfs algoritmasi
- SJFp.java - preemptive sjf
- SJFnp.java - non-preemptive sjf
- RR.java - round robin
- Pp.java - preemptive priority
- Pnp.java - non-preemptive priority
- Yaz.java - dosyaya yazma
- Web.java - html rapor olusturma

## CSV formati

```
ProcessID,ArrivalTime,BurstTime,Priority
P001,0,8,high
P002,2,4,normal
P003,5,2,low
```

Priority degerleri: high, normal, low

## Bonus

- Tum algoritmalar ayri threadlerde calisir (+70 puan)
- Interaktif web raporu olusturulur (+30 puan)
