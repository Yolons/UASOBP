package com.example.demospringboot.model;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Entitas Pelanggan, merupakan turunan dari Orang.
 * Menambahkan properti spesifik untuk pelanggan.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Entity
public class Pelanggan extends Orang {
    private String alamat; // Alamat pelanggan
    private String nomorSIM; // Nomor SIM pelanggan
}
