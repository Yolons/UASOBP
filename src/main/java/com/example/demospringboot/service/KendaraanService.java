package com.example.demospringboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demospringboot.model.Kendaraan;
import com.example.demospringboot.model.Mobil;
import com.example.demospringboot.model.Motor;
import com.example.demospringboot.repository.KendaraanRepository;
import com.example.demospringboot.repository.MobilRepository;
import com.example.demospringboot.repository.MotorRepository; // Import PenyewaanRepository
import com.example.demospringboot.repository.PenyewaanRepository; // Import Transactional

/**
 * Kelas layanan untuk mengelola operasi CRUD (Create, Read, Update, Delete)
 * pada entitas Kendaraan.
 * Mendukung penyimpanan dan penghapusan Mobil dan Motor.
 */
@Service
public class KendaraanService {

    @Autowired
    private KendaraanRepository kendaraanRepository; // Injeksi repository Kendaraan
    @Autowired
    private MobilRepository mobilRepository; // Injeksi repository Mobil
    @Autowired
    private MotorRepository motorRepository; // Injeksi repository Motor
    @Autowired
    private PenyewaanRepository penyewaanRepository; // Injeksi repository Penyewaan

    /**
     * Mengambil semua kendaraan yang ada.
     * 
     * @return daftar semua objek Kendaraan
     */
    public List<Kendaraan> getAllKendaraan() {
        return kendaraanRepository.findAll();
    }

    /**
     * Mengambil kendaraan berdasarkan plat nomor.
     * 
     * @param platNomor plat nomor kendaraan
     * @return Optional yang berisi objek Kendaraan jika ditemukan, kosong jika
     *         tidak
     */
    public Optional<Kendaraan> getKendaraanById(String platNomor) {
        return kendaraanRepository.findById(platNomor);
    }

    /**
     * Menyimpan objek Mobil baru atau memperbarui yang sudah ada.
     * 
     * @param mobil objek Mobil untuk disimpan
     * @return objek Mobil yang telah disimpan
     */
    public Kendaraan saveMobil(Mobil mobil) {
        return mobilRepository.save(mobil);
    }

    /**
     * Menyimpan objek Motor baru atau memperbarui yang sudah ada.
     * 
     * @param motor objek Motor untuk disimpan
     * @return objek Motor yang telah disimpan
     */
    public Kendaraan saveMotor(Motor motor) {
        return motorRepository.save(motor);
    }

    /**
     * Menghapus kendaraan berdasarkan plat nomor.
     * Sebelum menghapus kendaraan, akan menghapus semua entri penyewaan yang
     * terkait
     * untuk menghindari pelanggaran batasan foreign key (cascade delete manual).
     * 
     * @param platNomor plat nomor kendaraan yang akan dihapus
     */
    @Transactional // Memastikan seluruh operasi adalah transaksional
    public void deleteKendaraan(String platNomor) {
        // Pertama, hapus semua entri Penyewaan yang terkait dengan kendaraan ini
        penyewaanRepository.deleteByKendaraan_PlatNomor(platNomor);
        // Kemudian, hapus Kendaraan itu sendiri
        kendaraanRepository.deleteById(platNomor);
    }
}
