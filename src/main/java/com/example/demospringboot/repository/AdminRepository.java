package com.example.demospringboot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospringboot.model.Admin;

/**
 * Antar Repository untuk entitas Admin.
 * Menyediakan operasi CRUD standar dan pencarian kustom berdasarkan username.
 */
@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    /**
     * Mencari objek Admin berdasarkan username.
     * 
     * @param username username admin
     * @return Optional yang berisi objek Admin jika ditemukan, kosong jika tidak
     */
    Optional<Admin> findByUsername(String username);
}
