package id.ac.uniska.pbo2.p07.mini.proyek;

/**
 *
 * @author ASUS
 */
public class Buku {

    private String kode;
    private String judul;
    private String penerbit;
    private String kategori;
    private Status status;

    // Konstruktor
    public Buku(String kode, String judul,
                String penerbit, String kategori) {

        this.kode = kode;
        this.judul = judul;
        this.penerbit = penerbit;
        this.kategori = kategori;
        this.status = Status.TERSEDIA;
    }

    // Getter dan Setter Kode
    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    // Getter dan Setter Judul
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    // Getter dan Setter Penerbit
    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    // Getter dan Setter Kategori
    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // Getter dan Setter Status
    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // Method meminjam buku
    public void pinjam() {
        status = Status.DIPINJAM;
    }

    // Method mengembalikan buku
    public void kembalikan() {
        status = Status.TERSEDIA;
    }
}