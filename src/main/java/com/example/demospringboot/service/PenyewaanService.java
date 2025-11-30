package com.example.demospringboot.service;

import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.model.Penyewaan;
import com.example.demospringboot.repository.PenyewaanRepository;

/**
 * Kelas layanan untuk mengelola operasi bisnis terkait entitas Penyewaan.
 * Mencakup logika perhitungan total biaya dan durasi sewa.
 */
@Service
public class PenyewaanService {

    @Autowired
    private PenyewaanRepository penyewaanRepository; // Injeksi repository Penyewaan

    /**
     * Menyimpan objek Penyewaan baru atau memperbarui yang sudah ada.
     * Sebelum menyimpan, secara otomatis menghitung durasi hari dan total biaya sewa.
     * @param sewa objek Penyewaan untuk disimpan
     * @return objek Penyewaan yang telah disimpan
     */
    public Penyewaan simpanPenyewaan(Penyewaan sewa) {
        // Hitung durasiHari jika belum disediakan
        if (sewa.getTanggalSewa() != null && sewa.getTanggalKembali() != null) {
            long daysBetween = ChronoUnit.DAYS.between(sewa.getTanggalSewa(), sewa.getTanggalKembali());
            sewa.setDurasiHari((int) daysBetween);
        }

        // Hitung totalBiaya
        if (sewa.getKendaraan() != null && sewa.getDurasiHari() > 0) {
            double hargaSewaPerHari = sewa.getKendaraan().getHargaSewaPerHari();
            sewa.setTotalBiaya(sewa.getDurasiHari() * hargaSewaPerHari);
        }
        return penyewaanRepository.save(sewa);
    }

    /**
     * Mengambil semua transaksi penyewaan yang ada.
     * @return daftar semua objek Penyewaan
     */
    public java.util.List<Penyewaan> getAllPenyewaan() {
        return penyewaanRepository.findAll();
    }

    /**
     * Menghapus transaksi penyewaan berdasarkan ID.
     * @param id ID penyewaan yang akan dihapus
     */
    public void deletePenyewaan(String id) {
        penyewaanRepository.deleteById(id);
    }
}
