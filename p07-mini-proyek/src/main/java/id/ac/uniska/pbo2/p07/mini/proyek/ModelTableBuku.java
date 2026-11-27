package id.ac.uniska.pbo2.p07.mini.proyek;

/**
 *
 * @author ASUS
 */

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

public class ModelTableBuku extends AbstractTableModel {

    private final String[] namaKolom = {
        "Kode", "Judul", "Penerbit",
        "Kategori", "Status"
    };

    private final ArrayList<Buku> daftarBuku =
            new ArrayList<>();

    @Override
    public int getRowCount() {
        return daftarBuku.size();
    }

    @Override
    public int getColumnCount() {
        return namaKolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return namaKolom[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Buku buku = daftarBuku.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return buku.getKode();
            case 1:
                return buku.getJudul();
            case 2:
                return buku.getPenerbit();
            case 3:
                return buku.getKategori();
            case 4:
                return buku.getStatus();
            default:
                return null;
        }
    }

    // Mengambil objek buku
    public Buku getBukuAt(int rowIndex) {
        return daftarBuku.get(rowIndex);
    }

    // Menambahkan buku
    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
        int baris = daftarBuku.size() - 1;
        fireTableRowsInserted(baris, baris);
    }

    // Mengubah buku
    public void ubahBuku(int rowIndex, Buku buku) {
        daftarBuku.set(rowIndex, buku);
        fireTableRowsUpdated(rowIndex, rowIndex);
    }

    // Menghapus buku
    public void hapusBuku(int rowIndex) {
        daftarBuku.remove(rowIndex);
        fireTableRowsDeleted(rowIndex, rowIndex);
    }

    // Jumlah buku
    public int getJumlahBuku() {
        return daftarBuku.size();
    }

    // Jumlah buku tersedia
    public int getJumlahTersedia() {
        int jumlah = 0;

        for (Buku buku : daftarBuku) {
            if (buku.getStatus() == Status.TERSEDIA) {
                jumlah++;
            }
        }

        return jumlah;
    }

    // Jumlah buku yang sedang dipinjam
    public int getJumlahDipinjam() {
        return getJumlahBuku() - getJumlahTersedia();
    }

    // Memeriksa apakah kode sudah dipakai buku lain.
    // barisDiabaikan diisi nomor baris yang sedang diubah, atau -1 saat menambah.
    public boolean kodeSudahAda(String kode, int barisDiabaikan) {
        for (int i = 0; i < daftarBuku.size(); i++) {
            if (i != barisDiabaikan
                    && daftarBuku.get(i).getKode().equalsIgnoreCase(kode)) {
                return true;
            }
        }
        return false;
    }

    // Mencari nomor baris berdasarkan kode, mengembalikan -1 jika tidak ada
    public int cariBarisByKode(String kode) {
        for (int i = 0; i < daftarBuku.size(); i++) {
            if (daftarBuku.get(i).getKode().equalsIgnoreCase(kode)) {
                return i;
            }
        }
        return -1;
    }

    // Mengubah status buku menjadi dipinjam
    public void pinjamBuku(int rowIndex) {
        daftarBuku.get(rowIndex).pinjam();
        fireTableRowsUpdated(rowIndex, rowIndex);
    }

    // Mengubah status buku menjadi tersedia
    public void kembalikanBuku(int rowIndex) {
        daftarBuku.get(rowIndex).kembalikan();
        fireTableRowsUpdated(rowIndex, rowIndex);
    }

    // Mengosongkan seluruh data
    public void hapusSemua() {
        int jumlah = daftarBuku.size();
        if (jumlah == 0) {
            return;
        }
        daftarBuku.clear();
        fireTableRowsDeleted(0, jumlah - 1);
    }

    // Data contoh
    public void isiDataContoh() {

        tambahBuku(new Buku(
            "BK001", "Matematika Diskrit",
            "Informatika", "Matematika"
        ));

        tambahBuku(new Buku(
            "BK002", "Rekayasa Perangkat Lunak Terstruktur dan Berorientasi Objek",
            "Informatika", "Rekayasa Perangkat Lunak"
        ));

        tambahBuku(new Buku(
            "BK003", "Analisis dan Desain Sistem Informasi",
            "Andi", "Sistem Informasi"
        ));

        tambahBuku(new Buku(
            "BK004", "Pemodelan Visual dengan UML",
            "Graha Ilmu", "Pemodelan"
        ));

        Buku buku5 = new Buku(
            "BK005", "Pengenalan Sistem Informasi",
            "Andi", "Sistem Informasi"
        );

        buku5.pinjam();
        tambahBuku(buku5);
    }
}