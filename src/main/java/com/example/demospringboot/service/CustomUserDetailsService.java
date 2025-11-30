package com.example.demospringboot.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demospringboot.model.Admin;
import com.example.demospringboot.repository.AdminRepository;

/**
 * Implementasi kustom dari Spring Security's UserDetailsService.
 * Bertanggung jawab untuk memuat detail pengguna (Admin) dari database.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AdminRepository adminRepository; // Injeksi repository Admin

    /**
     * Memuat detail pengguna berdasarkan username.
     * Digunakan oleh Spring Security untuk proses autentikasi.
     * @param username username pengguna
     * @return UserDetails objek yang berisi informasi pengguna
     * @throws UsernameNotFoundException jika pengguna dengan username yang diberikan tidak ditemukan
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Mencari objek Admin berdasarkan username
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Admin not found with username: " + username));
        
        // Mengembalikan objek UserDetails dari Spring Security
        // Collections.emptyList() digunakan karena kita belum mengimplementasikan role/authority untuk Admin
        return new User(admin.getUsername(), admin.getPassword(), Collections.emptyList());
    }
}
