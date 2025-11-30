package com.example.demospringboot.model;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Entitas Motor, merupakan turunan dari Kendaraan.
 * Menambahkan properti spesifik untuk motor.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class Motor extends Kendaraan {
    private int kapasitasMesin; // Kapasitas mesin motor dalam cc
    private String jenisTransmisi; // Jenis transmisi motor

    /**
     * Mengimplementasikan metode dari kelas Kendaraan untuk mendapatkan tipe
     * kendaraan.
     * 
     * @return "Motor"
     */
    @Override
    public String getTipeKendaraan() {
        return "Motor";
    }

    /**
     * Mengimplementasikan metode dari kelas Kendaraan untuk mendapatkan detail
     * khusus motor.
     * 
     * @return kapasitas mesin dalam bentuk String
     */
    @Override
    public String getDetailKhusus() {
        return this.kapasitasMesin + " CC";
    }

    /**
     * Mengimplementasikan metode dari kelas Kendaraan untuk mendapatkan jenis
     * transmisi motor.
     * 
     * @return jenis transmisi motor dalam bentuk String
     */
    @Override
    public String getJenisTransmisi() {
        return this.jenisTransmisi;
    }
}
