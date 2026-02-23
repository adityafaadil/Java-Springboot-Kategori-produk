package com.example.kategori_produk.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProdukDto {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {
        @NotBlank(message = "Nama produk tidak boleh kosong")
        private String nama;

        private String deskripsi;

        @NotNull(message = "Harga tidak boleh kosong")
        @DecimalMin(value = "0.0", inclusive = false, message = "Harga harus lebih dari 0")
        private BigDecimal harga;

        @Min(value = 0, message = "Stok tidak boleh negatif")
        private Integer stok;

        private Boolean isAktif;

        @NotNull(message = "Kategori ID tidak boleh kosong")
        private Long kategoriId;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String nama;
        private String deskripsi;
        private BigDecimal harga;
        private Integer stok;
        private Boolean isAktif;
        private Long kategoriId;
        private String kategoriNama;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}
