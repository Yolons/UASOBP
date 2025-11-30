package com.example.demospringboot.model;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Entitas Mobil, merupakan turunan dari Kendaraan.
 * Menambahkan properti spesifik untuk mobil.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class Mobil extends Kendaraan {
    private int kapasitasPenumpang; // Kapasitas penumpang mobil
    private String jenisTransmisi; // Jenis transmisi mobil

    /**
     * Mengimplementasikan metode dari kelas Kendaraan untuk mendapatkan tipe kendaraan.
     * @return "Mobil"
     */
    @Override
    public String getTipeKendaraan() {
        return "Mobil";
    }

    /**
     * Mengimplementasikan metode dari kelas Kendaraan untuk mendapatkan detail khusus mobil.
     * @return kapasitas penumpang dalam bentuk String
     */
    @Override
    public String getDetailKhusus() {
        return this.kapasitasPenumpang + " Penumpang";
    }

    /**
     * Mengimplementasikan metode dari kelas Kendaraan untuk mendapatkan jenis transmisi mobil.
     * @return jenis transmisi mobil dalam bentuk String
     */
    @Override
    public String getJenisTransmisi() {
        return this.jenisTransmisi;
    }
}
