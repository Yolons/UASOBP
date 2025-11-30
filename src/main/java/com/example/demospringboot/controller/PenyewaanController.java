package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demospringboot.model.Penyewaan;
import com.example.demospringboot.repository.KendaraanRepository;
import com.example.demospringboot.repository.PelangganRepository;
import com.example.demospringboot.service.PenyewaanService;

/**
 * PenyewaanController
 * 
 * Controller ini bertanggung jawab untuk menangani semua request HTTP yang
 * berkaitan
 * dengan transaksi penyewaan kendaraan dalam aplikasi rental.
 * 
 * @Controller - Menandakan class ini sebagai Spring MVC Controller
 *             @RequestMapping("/penyewaan") - Semua endpoint dalam controller
 *             ini akan memiliki
 *             prefix URL "/penyewaan"
 * 
 *             Contoh: endpoint dengan @GetMapping akan menjadi /penyewaan
 *             endpoint dengan @GetMapping("/tambah") akan menjadi
 *             /penyewaan/tambah
 */
@Controller
@RequestMapping("/penyewaan")
public class PenyewaanController {

    /**
     * Dependency Injection untuk PenyewaanService
     * 
     * Service ini berisi business logic untuk operasi CRUD penyewaan seperti:
     * - Mengambil semua data penyewaan
     * - Menyimpan data penyewaan baru
     * - Menghitung total biaya, dll.
     */
    @Autowired
    private PenyewaanService penyewaanService;

    /**
     * Dependency Injection untuk KendaraanRepository
     * 
     * Repository ini digunakan untuk mengakses data kendaraan dari database.
     * Diperlukan untuk menampilkan pilihan kendaraan saat membuat penyewaan baru.
     */
    @Autowired
    private KendaraanRepository kendaraanRepository;

    /**
     * Dependency Injection untuk PelangganRepository
     * 
     * Repository ini digunakan untuk mengakses data pelanggan dari database.
     * Diperlukan untuk menampilkan pilihan pelanggan saat membuat penyewaan baru.
     */
    @Autowired
    private PelangganRepository pelangganRepository;

    /**
     * Endpoint untuk menampilkan daftar semua transaksi penyewaan
     * 
     * @param model - Object Model untuk membawa data ke view
     * @return String - Nama view template "penyewaan.html"
     * 
     *         URL: GET /penyewaan
     * 
     *         Method ini akan:
     *         1. Mengambil semua data penyewaan dari database melalui service
     *         2. Menambahkan data tersebut ke model dengan key "listPenyewaan"
     *         3. Mengembalikan view yang akan menampilkan tabel data penyewaan
     */
    @GetMapping
    public String listPenyewaan(Model model) {
        // Mengambil semua data penyewaan dari database
        model.addAttribute("listPenyewaan", penyewaanService.getAllPenyewaan());

        // Mengembalikan view "penyewaan" untuk menampilkan daftar transaksi
        return "penyewaan";
    }

    /**
     * Endpoint untuk menampilkan form tambah penyewaan baru
     * 
     * @param model - Object Model untuk membawa data ke view
     * @return String - Nama view template "tambah_penyewaan.html"
     *         Method ini akan:
     *         1. Membuat object Penyewaan kosong untuk binding dengan form
     *         2. Mengambil semua data kendaraan untuk dropdown/select option
     *         3. Mengambil semua data pelanggan untuk dropdown/select option
     *         4. Mengirim semua data tersebut ke view form
     */
    @GetMapping("/tambah")
    public String showFormForAdd(Model model) {
        // Membuat object Penyewaan baru (kosong) untuk di-bind dengan form input
        model.addAttribute("penyewaan", new Penyewaan());

        // Mengambil semua kendaraan dari database untuk ditampilkan sebagai pilihan
        // di form (biasanya dalam bentuk dropdown/select)
        model.addAttribute("listKendaraan", kendaraanRepository.findAll());

        // Mengambil semua pelanggan dari database untuk ditampilkan sebagai pilihan
        // di form (biasanya dalam bentuk dropdown/select)
        model.addAttribute("listPelanggan", pelangganRepository.findAll());

        // Mengembalikan view form untuk menambah penyewaan baru
        return "tambah_penyewaan";
    }

    /**
     * Endpoint untuk menyimpan data penyewaan baru ke database
     * 
     * @param penyewaan - Object Penyewaan yang sudah di-bind dari form input
     * @ModelAttribute akan otomatis mengambil data dari form
     *                 dan mengisi object Penyewaan
     * @return String - Redirect ke halaman daftar penyewaan
     * 
     *         URL: POST /penyewaan/simpan
     * 
     *         Method ini akan:
     *         1. Menerima data penyewaan dari form (auto-binding oleh Spring)
     *         2. Menyimpan data penyewaan ke database melalui service layer
     *         3. Redirect user kembali ke halaman daftar penyewaan
     * 
     *         Redirect digunakan untuk mencegah duplicate submission jika user
     *         refresh halaman
     *         (Pattern: Post-Redirect-Get / PRG Pattern)
     */
    @PostMapping("/simpan")
    public String simpanPenyewaan(@ModelAttribute("penyewaan") Penyewaan penyewaan) {
        // Menyimpan data penyewaan ke database melalui service layer
        // Service akan menangani business logic seperti validasi, perhitungan biaya,
        // dll.
        penyewaanService.simpanPenyewaan(penyewaan);

        // Redirect ke halaman daftar penyewaan setelah berhasil menyimpan
        // "redirect:" prefix memberitahu Spring untuk melakukan HTTP redirect
        return "redirect:/penyewaan";
    }
}
