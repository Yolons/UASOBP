package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospringboot.model.Kendaraan;

/**
 * Antar Repository untuk entitas Kendaraan (abstrak).
 * Menyediakan operasi CRUD standar untuk data Kendaraan.
 */
@Repository
public interface KendaraanRepository extends JpaRepository<Kendaraan, String> {
}
