package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demospringboot.service.KendaraanService;
import com.example.demospringboot.service.PenyewaanService;

/**
 * Controller untuk mengelola tampilan halaman publik yang berkaitan dengan pelanggan.
 * Menampilkan daftar kendaraan dan status penyewaan yang dapat diakses oleh semua pengguna.
 */
@Controller
public class PelangganController {

    @Autowired
    private KendaraanService kendaraanService; // Injeksi layanan Kendaraan

    @Autowired
    private PenyewaanService penyewaanService; // Injeksi layanan Penyewaan

    /**
     * Menampilkan halaman beranda pelanggan dengan daftar kendaraan dan status penyewaan.
     * Diakses melalui GET /pelanggan.
     * @param model Model untuk meneruskan daftar kendaraan dan penyewaan ke tampilan
     * @return nama tampilan "pelanggan"
     */
    @GetMapping("/pelanggan")
    public String pelangganHome(Model model) {
        model.addAttribute("listKendaraan", kendaraanService.getAllKendaraan());
        model.addAttribute("listPenyewaan", penyewaanService.getAllPenyewaan());
        return "pelanggan";
    }
}
