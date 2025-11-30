package com.example.demospringboot.config;

import com.example.demospringboot.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer; // Penting untuk disable CSRF jika perlu
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher; // Matcher yang lebih kuat

/**
 * Kelas konfigurasi untuk Spring Security.
 * Mengatur aturan akses URL, form login kustom, dan penanganan password.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Injeksi CustomUserDetailsService untuk memuat detail pengguna dari database
    private final CustomUserDetailsService userDetailsService;

    /**
     * Constructor untuk injeksi CustomUserDetailsService.
     * @param userDetailsService layanan untuk memuat detail pengguna
     */
    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    /**
     * Mendefinisikan bean PasswordEncoder.
     * Menggunakan NoOpPasswordEncoder untuk tujuan pengembangan (tanpa enkripsi password).
     * PENTING: Ganti dengan BCryptPasswordEncoder untuk produksi.
     * @return instansi PasswordEncoder
     */
    @Bean
    public static PasswordEncoder passwordEncoder() {
        // Untuk pengembangan, menggunakan NoOpPasswordEncoder agar bisa login dengan plaintext password.
        // Untuk PRODUKSI, ganti dengan return new BCryptPasswordEncoder();
        return org.springframework.security.crypto.password.NoOpPasswordEncoder.getInstance();
    }

    /**
     * Mengkonfigurasi SecurityFilterChain untuk mengatur aturan HTTP security.
     * @param http objek HttpSecurity untuk konfigurasi
     * @return SecurityFilterChain yang telah dikonfigurasi
     * @throws Exception jika terjadi error konfigurasi
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Nonaktifkan CSRF (Cross-Site Request Forgery) sementara untuk mempermudah debugging form login.
            // PENTING: Aktifkan kembali atau konfigurasikan dengan benar untuk produksi.
            .csrf(AbstractHttpConfigurer::disable)

            // 2. Atur Izin Akses URL berdasarkan Request Matchers
            .authorizeHttpRequests(auth -> auth
                // Izinkan akses ke sumber daya statis (CSS, JS, Gambar) - WAJIB PERMIT ALL
                .requestMatchers(new AntPathRequestMatcher("/css/**")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/js/**")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/images/**")).permitAll()
                
                // Izinkan akses ke halaman publik (Login, Home, List Kendaraan, Pelanggan) - WAJIB PERMIT ALL
                .requestMatchers(new AntPathRequestMatcher("/login")).permitAll() // Kunci perbaikan redirect loop
                .requestMatchers(new AntPathRequestMatcher("/")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/kendaraan")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/pelanggan")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/register")).permitAll()
                
                // Halaman Admin - WAJIB AUTHENTICATED (membutuhkan login)
                .requestMatchers(new AntPathRequestMatcher("/admin/**")).authenticated()
                
                // Semua request lainnya juga membutuhkan autentikasi (login)
                .anyRequest().authenticated()
            )

            // 3. Konfigurasi Form Login Kustom
            .formLogin(form -> form
                .loginPage("/login")            // URL Controller untuk menampilkan halaman login kustom
                .loginProcessingUrl("/login")   // URL tempat form HTML melakukan POST action (default Spring Security)
                .defaultSuccessUrl("/admin/dashboard", true) // Redirect ke sini setelah sukses login
                .failureUrl("/login?error=true") // Redirect ke sini jika login gagal
                .permitAll() // Izinkan akses ke semua URL login di atas agar tidak terjadi redirect loop
            )

            // 4. Konfigurasi Logout
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout")) // URL untuk proses logout
                .logoutSuccessUrl("/login?logout=true") // Redirect ke sini setelah sukses logout
                .permitAll() // Izinkan semua pengguna (termasuk yang belum login) untuk mengakses proses logout
            );

        return http.build();
    }

    /**
     * Mendefinisikan bean AuthenticationProvider.
     * Menggunakan DaoAuthenticationProvider untuk autentikasi berbasis database.
     * Mengatur CustomUserDetailsService dan PasswordEncoder yang akan digunakan.
     * @return instansi AuthenticationProvider
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService); // Menggunakan layanan detail pengguna kustom
        provider.setPasswordEncoder(passwordEncoder()); // Menggunakan password encoder yang telah didefinisikan
        return provider;
    }
}