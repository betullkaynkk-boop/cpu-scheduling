public class Surec {
    String id;
    int gelis;
    int islem;
    int oncelik;
    int kalan;
    int bas;
    int bit;

    public Surec(String id, int gelis, int islem, int oncelik) {
        this.id = id;
        this.gelis = gelis;
        this.islem = islem;
        this.oncelik = oncelik;
        this.kalan = islem;
        this.bas = -1;
        this.bit = -1;
    }

    public Surec kopyala() {
        Surec s = new Surec(id, gelis, islem, oncelik);
        s.kalan = islem;
        s.bas = -1;
        s.bit = -1;
        return s;
    }
}
