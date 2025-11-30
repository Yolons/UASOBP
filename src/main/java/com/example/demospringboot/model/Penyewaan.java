package com.example.demospringboot.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Entitas Penyewaan yang merepresentasikan transaksi penyewaan kendaraan.
 */
@Data
@Entity
public class Penyewaan {
    @Id
    private String idPenyewaan; // ID unik untuk transaksi penyewaan
    private LocalDate tanggalSewa; // Tanggal mulai sewa
    private LocalDate tanggalKembali; // Tanggal kendaraan dikembalikan
    private int durasiHari; // Durasi sewa dalam hari
    private double totalBiaya; // Total biaya sewa

    @ManyToOne
    @JoinColumn(name = "plat_nomor") // Kolom join untuk relasi ManyToOne ke Kendaraan
    private Kendaraan kendaraan; // Objek Kendaraan yang disewa

    @ManyToOne
    @JoinColumn(name = "id_pelanggan") // Kolom join untuk relasi ManyToOne ke Pelanggan
    private Pelanggan pelanggan; // Objek Pelanggan yang menyewa
}
