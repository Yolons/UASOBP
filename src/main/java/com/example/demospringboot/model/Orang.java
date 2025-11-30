package com.example.demospringboot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Data;

/**
 * Kelas abstrak Orang yang menjadi dasar untuk jenis orang spesifik
 * (Pelanggan).
 * Menggunakan strategi JOINED untuk inheritance.
 */
@Data
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Orang {
    @Id
    private String idOrang; // ID unik untuk orang
    private String nama; // Nama orang
    private String noHP; // Nomor telepon orang
}
