package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospringboot.model.Mobil;

/**
 * Antarmuka Repository untuk entitas Mobil.
 * Menyediakan operasi CRUD standar untuk data Mobil.
 */
@Repository
public interface MobilRepository extends JpaRepository<Mobil, String> {
}
