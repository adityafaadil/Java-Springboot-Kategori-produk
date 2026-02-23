package com.example.kategori_produk.controller;

import com.example.kategori_produk.dto.ApiResponse;
import com.example.kategori_produk.dto.KategoriDto;
import com.example.kategori_produk.service.KategoriService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kategori")
@RequiredArgsConstructor
public class KategoriController {

    private final KategoriService kategoriService;

    /**
     * GET /api/kategori?keyword=&page=0&size=10&sort=nama,asc
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<KategoriDto.Response>>> getAllKategori(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<KategoriDto.Response> result = kategoriService.getAllKategori(keyword, pageable);

        return ResponseEntity.ok(ApiResponse.success("Berhasil mengambil data kategori", result));
    }

    /**
     * GET /api/kategori/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<KategoriDto.Response>> getKategoriById(@PathVariable Long id) {
        KategoriDto.Response result = kategoriService.getKategoriById(id);
        return ResponseEntity.ok(ApiResponse.success("Berhasil mengambil data kategori", result));
    }

    /**
     * POST /api/kategori
     */
    @PostMapping
    public ResponseEntity<ApiResponse<KategoriDto.Response>> createKategori(
            @Valid @RequestBody KategoriDto.Request request) {
        KategoriDto.Response result = kategoriService.createKategori(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Kategori berhasil dibuat", result));
    }

    /**
     * PUT /api/kategori/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<KategoriDto.Response>> updateKategori(
            @PathVariable Long id,
            @Valid @RequestBody KategoriDto.Request request) {
        KategoriDto.Response result = kategoriService.updateKategori(id, request);
        return ResponseEntity.ok(ApiResponse.success("Kategori berhasil diupdate", result));
    }

    /**
     * DELETE /api/kategori/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteKategori(@PathVariable Long id) {
        kategoriService.deleteKategori(id);
        return ResponseEntity.ok(ApiResponse.success("Kategori berhasil dihapus", null));
    }
}
