package com.example.kategori_produk.controller;

import com.example.kategori_produk.dto.ApiResponse;
import com.example.kategori_produk.dto.ProdukDto;
import com.example.kategori_produk.service.ProdukService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/produk")
@RequiredArgsConstructor
public class ProdukController {

    private final ProdukService produkService;

    /**
     * GET /api/produk?keyword=&kategoriId=&hargaMin=&hargaMax=&isAktif=&page=0&size=10&sort=nama,asc
     *
     * Contoh penggunaan:
     * - Search by nama: /api/produk?keyword=laptop
     * - Filter by kategori: /api/produk?kategoriId=1
     * - Filter rentang harga: /api/produk?hargaMin=100000&hargaMax=500000
     * - Filter status: /api/produk?isAktif=true
     * - Kombinasi: /api/produk?keyword=laptop&kategoriId=1&hargaMax=5000000&isAktif=true
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProdukDto.Response>>> getAllProduk(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long kategoriId,
            @RequestParam(required = false) BigDecimal hargaMin,
            @RequestParam(required = false) BigDecimal hargaMax,
            @RequestParam(required = false) Boolean isAktif,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ProdukDto.Response> result = produkService.getAllProduk(
                keyword, kategoriId, hargaMin, hargaMax, isAktif, pageable);

        return ResponseEntity.ok(ApiResponse.success("Berhasil mengambil data produk", result));
    }

    /**
     * GET /api/produk/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProdukDto.Response>> getProdukById(@PathVariable Long id) {
        ProdukDto.Response result = produkService.getProdukById(id);
        return ResponseEntity.ok(ApiResponse.success("Berhasil mengambil data produk", result));
    }

    /**
     * POST /api/produk
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ProdukDto.Response>> createProduk(
            @Valid @RequestBody ProdukDto.Request request) {
        ProdukDto.Response result = produkService.createProduk(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Produk berhasil dibuat", result));
    }

    /**
     * PUT /api/produk/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProdukDto.Response>> updateProduk(
            @PathVariable Long id,
            @Valid @RequestBody ProdukDto.Request request) {
        ProdukDto.Response result = produkService.updateProduk(id, request);
        return ResponseEntity.ok(ApiResponse.success("Produk berhasil diupdate", result));
    }

    /**
     * DELETE /api/produk/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduk(@PathVariable Long id) {
        produkService.deleteProduk(id);
        return ResponseEntity.ok(ApiResponse.success("Produk berhasil dihapus", null));
    }
}
