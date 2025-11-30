package com.example.demospringboot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Data;

/**
 * Kelas abstrak Kendaraan yang menjadi dasar untuk jenis kendaraan spesifik
 * (Mobil, Motor).
 * Menggunakan strategi JOINED untuk inheritance.
 */
@Data
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Kendaraan {
    @Id
    private String platNomor; // Nomor plat kendaraan sebagai ID unik
    private String merk; // Merk atau merek kendaraan
    private int tahun; // Tahun pembuatan kendaraan
    private double hargaSewaPerHari; // Harga sewa per hari

    /**
     * Metode abstrak untuk mendapatkan tipe kendaraan (misal: "Mobil", "Motor").
     * Akan diimplementasikan oleh kelas turunan.
     * 
     * @return tipe kendaraan dalam bentuk String
     */
    public abstract String getTipeKendaraan();

    /**
     * Metode abstrak untuk mendapatkan detail khusus kendaraan (misal: kapasitas
     * penumpang, kapasitas mesin).
     * kan diimplementasikan oleh kelas turunan.
     * 
     * @return detail khusus kendaraan dalam bentuk String
     */
    public abstract String getDetailKhusus();

    /**
     * Metode abstrak untuk mendapatkan informasi transmisi kendaraan.
     * Akan diimplementasikan oleh kelas turunan.
     * 
     * @return jenis transmisi dalam bentuk String
     */
    public abstract String getJenisTransmisi();
}
