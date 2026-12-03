/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Latihan mandiri P11: CRUD tabel anggota.
 * Semua query memakai PreparedStatement dan semua resource ditutup dengan try-with-resources.
 */
public class CrudAnggotaKonsol {

    /** Data ringkas satu anggota yang dibaca dari database. */
    private record Anggota(String npm, String nama, String prodi) { }

    private static final String NPM_UJI = "2410099999";
    private static final String NPM_PUNYA_PEMINJAMAN = "2410010001";

    public static void main(String[] args) {
        try {
            judul("1. Data anggota awal");
            tampilkanSemua();

            judul("2. Menambah anggota uji");
            int idBaru = tambah(NPM_UJI, "Anggota Uji", "Teknik Informatika", "uji@contoh.com");
            System.out.println("Tersimpan dengan id " + idBaru);

            judul("3. Mencari nama yang mengandung 'uji'");
            cariNama("uji");

            judul("4. Mengubah email anggota uji");
            ubahEmail(NPM_UJI, "uji.baru@contoh.com");

            judul("5. Menghapus anggota uji");
            hapusNpm(NPM_UJI);
            tampilkanSemua();

            judul("6. Menghapus anggota yang sudah pernah meminjam buku");
            hapusNpm(NPM_PUNYA_PEMINJAMAN);

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("DITOLAK oleh constraint MySQL: " + e.getMessage());
            System.out.println("Penyebab: anggota ini masih dipakai di tabel peminjaman (foreign key).");
        } catch (SQLException e) {
            System.out.println("Terjadi kesalahan database: " + e.getMessage());
        }
    }

    /** CREATE: menyimpan anggota baru, mengembalikan id yang dibuat MySQL. */
    static int tambah(String npm, String nama, String prodi, String email) throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection koneksi = KoneksiDatabase.buka();
             PreparedStatement perintah = koneksi.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            perintah.setString(1, npm);
            perintah.setString(2, nama);
            perintah.setString(3, prodi);
            perintah.setString(4, email);
            perintah.executeUpdate();

            try (ResultSet hasil = perintah.getGeneratedKeys()) {
                hasil.next();
                return hasil.getInt(1);
            }
        }
    }

    /** READ: menampilkan NPM, nama, dan prodi, diurutkan berdasarkan NPM. */
    static void tampilkanSemua() throws SQLException {
        cetak(ambilDaftar("SELECT npm, nama, prodi FROM anggota ORDER BY npm"));
    }

    /** READ dengan parameter: anggota yang namanya mengandung kata tertentu. */
    static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota WHERE nama LIKE ? ORDER BY npm";
        List<Anggota> hasil = ambilDaftar(sql, "%" + kata + "%");
        if (hasil.isEmpty()) {
            System.out.println("(tidak ada anggota yang cocok dengan \"" + kata + "\")");
        } else {
            cetak(hasil);
        }
    }

    /** UPDATE: mengubah email berdasarkan NPM dan mencetak jumlah baris terpengaruh. */
    static void ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection koneksi = KoneksiDatabase.buka();
             PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, emailBaru);
            perintah.setString(2, npm);
            int jumlah = perintah.executeUpdate();
            System.out.println("Email diubah. Baris terpengaruh: " + jumlah);
        }
    }

    /** DELETE: menghapus anggota berdasarkan NPM. */
    static void hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection koneksi = KoneksiDatabase.buka();
             PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, npm);
            int jumlah = perintah.executeUpdate();
            System.out.println("Anggota " + npm + " dihapus. Baris terpengaruh: " + jumlah);
        }
    }

    // ---------- Method pembantu ----------

    /** Menjalankan SELECT (dengan parameter teks opsional) dan mengumpulkan hasilnya ke List. */
    private static List<Anggota> ambilDaftar(String sql, String... parameter) throws SQLException {
        List<Anggota> daftar = new ArrayList<>();
        try (Connection koneksi = KoneksiDatabase.buka();
             PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            for (int i = 0; i < parameter.length; i++) {
                perintah.setString(i + 1, parameter[i]);
            }
            try (ResultSet hasil = perintah.executeQuery()) {
                while (hasil.next()) {
                    daftar.add(new Anggota(
                            hasil.getString("npm"),
                            hasil.getString("nama"),
                            hasil.getString("prodi")));
                }
            }
        }
        return daftar;
    }

    private static void cetak(List<Anggota> daftar) {
        for (Anggota a : daftar) {
            System.out.println(String.format("%-12s| %-20s| %s", a.npm(), a.nama(), a.prodi()));
        }
    }

    private static void judul(String teks) {
        System.out.println("\n=== " + teks + " ===");
    }
}