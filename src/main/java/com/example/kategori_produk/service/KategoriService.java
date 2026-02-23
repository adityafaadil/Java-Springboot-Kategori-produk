package com.example.kategori_produk.service;

import com.example.kategori_produk.dto.KategoriDto;
import com.example.kategori_produk.entity.Kategori;
import com.example.kategori_produk.exception.ResourceNotFoundException;
import com.example.kategori_produk.repository.KategoriRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KategoriService {

    private final KategoriRepository kategoriRepository;

    public Page<KategoriDto.Response> getAllKategori(String keyword, Pageable pageable) {
        return kategoriRepository.searchKategori(keyword, pageable)
                .map(this::toResponse);
    }

    public KategoriDto.Response getKategoriById(Long id) {
        Kategori kategori = findById(id);
        return toResponse(kategori);
    }

    @Transactional
    public KategoriDto.Response createKategori(KategoriDto.Request request) {
        if (kategoriRepository.existsByNama(request.getNama())) {
            throw new IllegalArgumentException("Kategori dengan nama '" + request.getNama() + "' sudah ada");
        }

        Kategori kategori = Kategori.builder()
                .nama(request.getNama())
                .deskripsi(request.getDeskripsi())
                .build();

        return toResponse(kategoriRepository.save(kategori));
    }

    @Transactional
    public KategoriDto.Response updateKategori(Long id, KategoriDto.Request request) {
        Kategori kategori = findById(id);

        // Cek nama duplikat jika berubah
        if (!kategori.getNama().equals(request.getNama())
                && kategoriRepository.existsByNama(request.getNama())) {
            throw new IllegalArgumentException("Kategori dengan nama '" + request.getNama() + "' sudah ada");
        }

        kategori.setNama(request.getNama());
        kategori.setDeskripsi(request.getDeskripsi());

        return toResponse(kategoriRepository.save(kategori));
    }

    @Transactional
    public void deleteKategori(Long id) {
        Kategori kategori = findById(id);
        kategoriRepository.delete(kategori);
    }

    private Kategori findById(Long id) {
        return kategoriRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kategori tidak ditemukan dengan id: " + id));
    }

    private KategoriDto.Response toResponse(Kategori kategori) {
        int jumlahProduk = kategori.getProdukList() != null ? kategori.getProdukList().size() : 0;
        return KategoriDto.Response.builder()
                .id(kategori.getId())
                .nama(kategori.getNama())
                .deskripsi(kategori.getDeskripsi())
                .createdAt(kategori.getCreatedAt())
                .updatedAt(kategori.getUpdatedAt())
                .jumlahProduk(jumlahProduk)
                .build();
    }
}
