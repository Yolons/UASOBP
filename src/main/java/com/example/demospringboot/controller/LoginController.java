package com.example.demospringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller untuk menangani permintaan terkait halaman login.
 */
@Controller
public class LoginController {

    /**
     * Menampilkan halaman login kustom.
     * Diakses melalui GET /login.
     * @return nama tampilan "login"
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
