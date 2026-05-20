package tr.edu.atauni.hafizaoyunu;

public class Skor {

    public String isim;
    public int skor;
    public int sure;

    public Skor() { } // Firebase şart

    public Skor(String isim, int skor, int sure) {
        this.isim = isim;
        this.skor = skor;
        this.sure = sure;
    }
}
