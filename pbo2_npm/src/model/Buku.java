package model;

public class Buku {
    private String idBuku;
    private String judulBuku;
    private String pengarang;
    private String penerbit;
    private int tahunTerbit;
    private int stok;
    private int harga;

    public Buku() {}

    public Buku(String idBuku, String judulBuku, String pengarang, String penerbit,
                int tahunTerbit, int stok, int harga) {
        this.idBuku = idBuku;
        this.judulBuku = judulBuku;
        this.pengarang = pengarang;
        this.penerbit = penerbit;
        this.tahunTerbit = tahunTerbit;
        this.stok = stok;
        this.harga = harga;
    }

    public String getIdBuku() { return idBuku; }
    public void setIdBuku(String idBuku) { this.idBuku = idBuku; }

    public String getJudulBuku() { return judulBuku; }
    public void setJudulBuku(String judulBuku) { this.judulBuku = judulBuku; }

    public String getPengarang() { return pengarang; }
    public void setPengarang(String pengarang) { this.pengarang = pengarang; }

    public String getPenerbit() { return penerbit; }
    public void setPenerbit(String penerbit) { this.penerbit = penerbit; }

    public int getTahunTerbit() { return tahunTerbit; }
    public void setTahunTerbit(int tahunTerbit) { this.tahunTerbit = tahunTerbit; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public int getHarga() { return harga; }
    public void setHarga(int harga) { this.harga = harga; }
}
