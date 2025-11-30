package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demospringboot.model.Penyewaan;

/**
 * Antarmuka Repository untuk entitas Penyewaan.
 * Menyediakan operasi CRUD standar dan kustom untuk data Penyewaan.
 */
@Repository
public interface PenyewaanRepository extends JpaRepository<Penyewaan, String> {
    /**
     * Menghapus semua entitas Penyewaan yang terkait dengan plat nomor kendaraan tertentu.
     * Digunakan untuk cascade delete manual saat kendaraan dihapus.
     * @param platNomor plat nomor kendaraan
     */
    @Modifying
    @Transactional
    void deleteByKendaraan_PlatNomor(String platNomor);
}
