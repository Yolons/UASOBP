package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demospringboot.service.KendaraanService;

/**
 * KendaraanController
 * 
 * Controller ini bertanggung jawab untuk menangani semua request HTTP yang
 * berkaitan
 * dengan data kendaraan dalam aplikasi rental kendaraan.
 * 
 * Anotasi @Controller menandakan bahwa class ini adalah Spring MVC Controller
 * yang akan menangani request dari client dan mengembalikan view (halaman
 * HTML).
 */
@Controller
public class KendaraanController {

    /**
     * Dependency Injection untuk KendaraanService
     * 
     * @Autowired digunakan untuk melakukan automatic dependency injection.
     *            Spring akan secara otomatis membuat instance dari KendaraanService
     *            dan meng-inject-nya ke dalam controller ini.
     * 
     *            KendaraanService berisi logika untuk operasi CRUD kendaraan.
     */
    @Autowired
    private KendaraanService kendaraanService;

    /**
     * Endpoint untuk menampilkan daftar semua kendaraan
     * 
     * @param model - Object Model dari Spring MVC yang digunakan untuk membawa data
     *              dari controller ke view (template Thymeleaf)
     * @return String - Nama view template yang akan di-render (kendaraan_list.html)
     * 
     *         Method ini akan dipanggil ketika user mengakses URL: /kendaraan
     *         Data semua kendaraan akan diambil dari service layer dan ditambahkan
     *         ke model
     *         dengan nama attribute "listKendaraan" yang dapat diakses di template
     *         Thymeleaf.
     */
    @GetMapping("/kendaraan")
    public String listKendaraan(Model model) {
        // Mengambil semua data kendaraan dari database melalui service layer
        // dan menambahkannya ke model dengan key "listKendaraan"
        model.addAttribute("listKendaraan", kendaraanService.getAllKendaraan());

        // Mengembalikan nama view template "kendaraan_list" yang akan di-render
        // Spring akan mencari file kendaraan_list.html di folder templates
        return "kendaraan_list"; // Menggunakan Thymeleaf template engine
    }

    /**
     * Endpoint untuk halaman home/beranda aplikasi
     * 
     * @param model - Object Model untuk membawa data ke view
     * @return String - Nama view template home.html
     * 
     *         Method ini akan dipanggil ketika user mengakses root URL: /
     *         Halaman home akan menampilkan daftar kendaraan yang tersedia untuk
     *         disewa.
     */
    @GetMapping("/")
    public String home(Model model) {
        // Mengambil semua data kendaraan untuk ditampilkan di halaman home
        model.addAttribute("listKendaraan", kendaraanService.getAllKendaraan());

        // Mengembalikan view "home" yang akan menampilkan halaman utama aplikasi
        return "home";
    }
}
