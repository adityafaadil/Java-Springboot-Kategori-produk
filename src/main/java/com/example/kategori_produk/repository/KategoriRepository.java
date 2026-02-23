package com.example.kategori_produk.repository;

import com.example.kategori_produk.entity.Kategori;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface KategoriRepository extends JpaRepository<Kategori, Long> {

    Optional<Kategori> findByNama(String nama);

    boolean existsByNama(String nama);

    // Search berdasarkan nama atau deskripsi
    @Query("SELECT k FROM Kategori k WHERE " +
           "(:keyword IS NULL OR LOWER(k.nama) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(k.deskripsi) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Kategori> searchKategori(@Param("keyword") String keyword, Pageable pageable);
}
