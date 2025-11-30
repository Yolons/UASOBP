package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospringboot.model.Pelanggan;

/**
 * Antarmuka Repository untuk entitas Pelanggan.
 * Menyediakan operasi CRUD standar untuk data Pelanggan.
 */
@Repository
public interface PelangganRepository extends JpaRepository<Pelanggan, String> {
}
