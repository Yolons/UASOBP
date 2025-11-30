package com.example.demospringboot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

/**
 * Entitas Admin yang merepresentasikan pengguna administrator sistem.
 */
@Data
@Entity
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ID unik untuk admin, dihasilkan secara otomatis
    private String username; // Username admin untuk login
    private String password; // Password admin (sebaiknya dienkripsi)
}
