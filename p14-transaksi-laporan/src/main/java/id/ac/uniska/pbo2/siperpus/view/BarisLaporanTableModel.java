/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.Format;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarisLaporanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"ID", "NPM", "Anggota", "Kode", "Judul",
        "Pinjam", "Jatuh Tempo", "Kembali", "Denda", "Status"};

    private List<BarisLaporan> data = new ArrayList<>();
    private LocalDate acuan = LocalDate.now();

    public void setData(List<BarisLaporan> data, LocalDate acuan) {
        this.data = new ArrayList<>(data);
        this.acuan = acuan;
        fireTableDataChanged();
    }

    public BarisLaporan getBaris(int indeks) {
        return data.get(indeks);
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int k) { return KOLOM[k]; }

    @Override
    public Class<?> getColumnClass(int k) {
        return switch (k) {
            case 0 -> Integer.class;
            case 8 -> Long.class;   // denda tetap angka, bukan teks
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int b, int k) {
        BarisLaporan r = data.get(b);
        return switch (k) {
            case 0 -> r.idPeminjaman();
            case 1 -> r.npm();
            case 2 -> r.namaAnggota();
            case 3 -> r.kodeBuku();
            case 4 -> r.judulBuku();
            case 5 -> Format.tanggal(r.tanggalPinjam());
            case 6 -> Format.tanggal(r.jatuhTempo());
            case 7 -> Format.tanggal(r.tanggalKembali());
            case 8 -> r.denda();
            default -> r.status(acuan);
        };
    }
}
