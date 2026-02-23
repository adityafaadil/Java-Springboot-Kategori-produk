package com.example.kategori_produk.service;

import com.example.kategori_produk.dto.ProdukDto;
import com.example.kategori_produk.entity.Kategori;
import com.example.kategori_produk.entity.Produk;
import com.example.kategori_produk.exception.ResourceNotFoundException;
import com.example.kategori_produk.repository.KategoriRepository;
import com.example.kategori_produk.repository.ProdukRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProdukService {

    private final ProdukRepository produkRepository;
    private final KategoriRepository kategoriRepository;

    public Page<ProdukDto.Response> getAllProduk(
            String keyword,
            Long kategoriId,
            BigDecimal hargaMin,
            BigDecimal hargaMax,
            Boolean isAktif,
            Pageable pageable) {

        return produkRepository.searchAndFilter(keyword, kategoriId, hargaMin, hargaMax, isAktif, pageable)
                .map(this::toResponse);
    }

    public ProdukDto.Response getProdukById(Long id) {
        return toResponse(findById(id));
    }

    @Transactional
    public ProdukDto.Response createProduk(ProdukDto.Request request) {
        Kategori kategori = findKategoriById(request.getKategoriId());

        Produk produk = Produk.builder()
                .nama(request.getNama())
                .deskripsi(request.getDeskripsi())
                .harga(request.getHarga())
                .stok(request.getStok() != null ? request.getStok() : 0)
                .isAktif(request.getIsAktif() != null ? request.getIsAktif() : true)
                .kategori(kategori)
                .build();

        return toResponse(produkRepository.save(produk));
    }

    @Transactional
    public ProdukDto.Response updateProduk(Long id, ProdukDto.Request request) {
        Produk produk = findById(id);
        Kategori kategori = findKategoriById(request.getKategoriId());

        produk.setNama(request.getNama());
        produk.setDeskripsi(request.getDeskripsi());
        produk.setHarga(request.getHarga());
        produk.setStok(request.getStok() != null ? request.getStok() : produk.getStok());
        produk.setIsAktif(request.getIsAktif() != null ? request.getIsAktif() : produk.getIsAktif());
        produk.setKategori(kategori);

        return toResponse(produkRepository.save(produk));
    }

    @Transactional
    public void deleteProduk(Long id) {
        Produk produk = findById(id);
        produkRepository.delete(produk);
    }

    private Produk findById(Long id) {
        return produkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produk tidak ditemukan dengan id: " + id));
    }

    private Kategori findKategoriById(Long id) {
        return kategoriRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kategori tidak ditemukan dengan id: " + id));
    }

    private ProdukDto.Response toResponse(Produk produk) {
        return ProdukDto.Response.builder()
                .id(produk.getId())
                .nama(produk.getNama())
                .deskripsi(produk.getDeskripsi())
                .harga(produk.getHarga())
                .stok(produk.getStok())
                .isAktif(produk.getIsAktif())
                .kategoriId(produk.getKategori().getId())
                .kategoriNama(produk.getKategori().getNama())
                .createdAt(produk.getCreatedAt())
                .updatedAt(produk.getUpdatedAt())
                .build();
    }
}
