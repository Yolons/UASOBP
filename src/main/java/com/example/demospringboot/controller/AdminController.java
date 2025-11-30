package com.example.demospringboot.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demospringboot.model.Kendaraan;
import com.example.demospringboot.model.Mobil;
import com.example.demospringboot.model.Motor;
import com.example.demospringboot.service.KendaraanService;
import com.example.demospringboot.repository.PelangganRepository; // Import PelangganRepository
import com.example.demospringboot.service.PenyewaanService; // Import PenyewaanService
import com.example.demospringboot.model.Penyewaan; // Import Penyewaan
import com.example.demospringboot.model.Pelanggan; // Import Pelanggan

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private KendaraanService kendaraanService;

    @Autowired
    private PelangganRepository pelangganRepository; // Inject PelangganRepository

    @Autowired
    private PenyewaanService penyewaanService; // Inject PenyewaanService

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("listKendaraan", kendaraanService.getAllKendaraan());
        return "admin_dashboard";
    }

    @GetMapping("/tambah-kendaraan")
    public String showFormForAddKendaraan(Model model) {
        model.addAttribute("kendaraan", new Kendaraan() {
        }); // Dummy abstract instance
        model.addAttribute("mobil", new Mobil());
        model.addAttribute("motor", new Motor());
        model.addAttribute("jenis", "Mobil"); // Tipe awal untuk kendaraan
        return "form_kendaraan";
    }

    @PostMapping("/simpan-mobil")
    public String saveMobil(@ModelAttribute("mobil") Mobil mobil) {
        kendaraanService.saveMobil(mobil);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/simpan-motor")
    public String saveMotor(@ModelAttribute("motor") Motor motor) {
        kendaraanService.saveMotor(motor);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/edit-kendaraan/{platNomor}")
    public String showFormForUpdateKendaraan(@PathVariable String platNomor, Model model) {
        Optional<Kendaraan> kendaraan = kendaraanService.getKendaraanById(platNomor);
        if (kendaraan.isPresent()) {
            Kendaraan k = kendaraan.get();
            model.addAttribute("kendaraan", k); // untuk kolom berbagi

            if (k instanceof Mobil) {
                model.addAttribute("mobil", (Mobil) k);
                model.addAttribute("motor", new Motor());
                model.addAttribute("type", "mobil");
            } else if (k instanceof Motor) {
                model.addAttribute("motor", (Motor) k);
                model.addAttribute("mobil", new Mobil());
                model.addAttribute("type", "motor");
            }
            return "form_kendaraan";
        } else {
            return "redirect:/admin/dashboard";
        }
    }

    @GetMapping("/delete-kendaraan/{platNomor}")
    public String deleteKendaraan(@PathVariable String platNomor) {
        kendaraanService.deleteKendaraan(platNomor);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/pelanggan")
    public String listPelanggan(Model model) {
        model.addAttribute("listPelanggan", pelangganRepository.findAll());
        return "admin_pelanggan";
    }

    @GetMapping("/penyewaan")
    public String listPenyewaanAdmin(Model model) {
        model.addAttribute("listPenyewaan", penyewaanService.getAllPenyewaan());
        return "admin_penyewaan";
    }

    @GetMapping("/tambah-penyewaan")
    public String showFormForAddPenyewaan(Model model) {
        model.addAttribute("penyewaan", new Penyewaan());
        model.addAttribute("listPelanggan", pelangganRepository.findAll());
        model.addAttribute("listKendaraan", kendaraanService.getAllKendaraan());
        return "form_penyewaan";
    }

    @PostMapping("/simpan-penyewaan")
    public String simpanPenyewaan(@ModelAttribute("penyewaan") Penyewaan penyewaan) {
        // Logika kalkulasi totalBiaya di PenyewaanService.simpanPenyewaan
        penyewaanService.simpanPenyewaan(penyewaan);
        return "redirect:/admin/penyewaan";
    }

    @GetMapping("/tambah-pelanggan")
    public String showFormForAddPelanggan(Model model) {
        model.addAttribute("pelanggan", new Pelanggan());
        return "form_pelanggan";
    }

    @PostMapping("/simpan-pelanggan")
    public String simpanPelanggan(@ModelAttribute("pelanggan") Pelanggan pelanggan) {
        pelangganRepository.save(pelanggan);
        return "redirect:/admin/pelanggan";
    }

    @GetMapping("/edit-pelanggan/{id}")
    public String showFormForUpdatePelanggan(@PathVariable String id, Model model) {
        Optional<Pelanggan> pelanggan = pelangganRepository.findById(id);
        if (pelanggan.isPresent()) {
            model.addAttribute("pelanggan", pelanggan.get());
            return "form_pelanggan";
        } else {
            return "redirect:/admin/pelanggan";
        }
    }

    @GetMapping("/delete-pelanggan/{id}")
    public String deletePelanggan(@PathVariable String id) {
        pelangganRepository.deleteById(id);
        return "redirect:/admin/pelanggan";
    }

    @GetMapping("/delete-penyewaan/{id}")
    public String deletePenyewaan(@PathVariable String id) {
        penyewaanService.deletePenyewaan(id);
        return "redirect:/admin/penyewaan";
    }
}
