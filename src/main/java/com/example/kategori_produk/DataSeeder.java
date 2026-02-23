package com.example.kategori_produk;

import com.example.kategori_produk.entity.Kategori;
import com.example.kategori_produk.entity.Produk;
import com.example.kategori_produk.repository.KategoriRepository;
import com.example.kategori_produk.repository.ProdukRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final KategoriRepository kategoriRepository;
    private final ProdukRepository produkRepository;

    @Override
    public void run(String... args) throws Exception {
        if (kategoriRepository.count() > 0) {
            log.info("Data sudah ada, skip seeding.");
            return;
        }

        log.info("Seeding data awal...");

        // Buat Kategori
        Kategori elektronik = kategoriRepository.save(Kategori.builder()
                .nama("Elektronik")
                .deskripsi("Produk-produk elektronik seperti laptop, HP, TV, dll")
                .build());

        Kategori fashion = kategoriRepository.save(Kategori.builder()
                .nama("Fashion")
                .deskripsi("Pakaian, sepatu, aksesoris")
                .build());

        Kategori makanan = kategoriRepository.save(Kategori.builder()
                .nama("Makanan & Minuman")
                .deskripsi("Berbagai produk makanan dan minuman")
                .build());

        // Buat Produk
        produkRepository.saveAll(List.of(
            Produk.builder()
                .nama("Laptop Asus VivoBook 14")
                .deskripsi("Laptop ringan dengan prosesor Intel Core i5, RAM 8GB, SSD 512GB")
                .harga(new BigDecimal("7500000"))
                .stok(15)
                .isAktif(true)
                .kategori(elektronik)
                .build(),

            Produk.builder()
                .nama("Samsung Galaxy A54")
                .deskripsi("Smartphone dengan kamera 50MP, baterai 5000mAh")
                .harga(new BigDecimal("4200000"))
                .stok(30)
                .isAktif(true)
                .kategori(elektronik)
                .build(),

            Produk.builder()
                .nama("Earphone Bluetooth JBL")
                .deskripsi("Earphone wireless dengan noise cancelling")
                .harga(new BigDecimal("350000"))
                .stok(50)
                .isAktif(true)
                .kategori(elektronik)
                .build(),

            Produk.builder()
                .nama("Kaos Polos Premium")
                .deskripsi("Kaos polos bahan cotton combed 30s, tersedia berbagai warna")
                .harga(new BigDecimal("85000"))
                .stok(100)
                .isAktif(true)
                .kategori(fashion)
                .build(),

            Produk.builder()
                .nama("Sepatu Sneakers Nike Air")
                .deskripsi("Sepatu sneakers pria/wanita, nyaman untuk sehari-hari")
                .harga(new BigDecimal("850000"))
                .stok(25)
                .isAktif(true)
                .kategori(fashion)
                .build(),

            Produk.builder()
                .nama("Jaket Hoodie Fleece")
                .deskripsi("Jaket hoodie tebal berbahan fleece, cocok untuk cuaca dingin")
                .harga(new BigDecimal("250000"))
                .stok(0)
                .isAktif(false)  // contoh produk non-aktif
                .kategori(fashion)
                .build(),

            Produk.builder()
                .nama("Kopi Arabika Gayo 500gr")
                .deskripsi("Biji kopi arabika dari Aceh Gayo, sangat aroma")
                .harga(new BigDecimal("120000"))
                .stok(80)
                .isAktif(true)
                .kategori(makanan)
                .build(),

            Produk.builder()
                .nama("Teh Hijau Organik")
                .deskripsi("Teh hijau organik dari pegunungan, tanpa bahan pengawet")
                .harga(new BigDecimal("45000"))
                .stok(60)
                .isAktif(true)
                .kategori(makanan)
                .build()
        ));

        log.info("Seeding selesai! {} kategori, {} produk.", 
            kategoriRepository.count(), produkRepository.count());
    }
}
