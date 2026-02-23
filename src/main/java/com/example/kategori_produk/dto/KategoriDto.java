package com.example.kategori_produk.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public class KategoriDto {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {
        @NotBlank(message = "Nama kategori tidak boleh kosong")
        private String nama;
        private String deskripsi;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String nama;
        private String deskripsi;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private int jumlahProduk;
    }
}
