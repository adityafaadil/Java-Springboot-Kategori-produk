package com.example.kategori_produk.repository;

import com.example.kategori_produk.entity.Produk;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {

    /**
     * Search dan filter produk dengan berbagai parameter:
     * - keyword: cari berdasarkan nama atau deskripsi
     * - kategoriId: filter berdasarkan kategori
     * - hargaMin & hargaMax: filter berdasarkan rentang harga
     * - isAktif: filter berdasarkan status
     */
    @Query("SELECT p FROM Produk p JOIN p.kategori k WHERE " +
           "(:keyword IS NULL OR LOWER(p.nama) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "   OR LOWER(p.deskripsi) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:kategoriId IS NULL OR k.id = :kategoriId) " +
           "AND (:hargaMin IS NULL OR p.harga >= :hargaMin) " +
           "AND (:hargaMax IS NULL OR p.harga <= :hargaMax) " +
           "AND (:isAktif IS NULL OR p.isAktif = :isAktif)")
    Page<Produk> searchAndFilter(
            @Param("keyword") String keyword,
            @Param("kategoriId") Long kategoriId,
            @Param("hargaMin") BigDecimal hargaMin,
            @Param("hargaMax") BigDecimal hargaMax,
            @Param("isAktif") Boolean isAktif,
            Pageable pageable
    );
}
