package id.zidan.myquran;

public class Book {
    private int nomorJuz;
    private int halaman;

    public Book(int nomorJuz, int halaman) {
        this.nomorJuz = nomorJuz;
        this.halaman = halaman;
    }

    public int getNomorJuz() {
        return nomorJuz;
    }

    public int getHalaman() {
        return halaman;
    }


}
