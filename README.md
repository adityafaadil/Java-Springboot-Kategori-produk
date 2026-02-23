# Spring Boot - Manajemen Kategori & Produk

Aplikasi REST API sederhana untuk manajemen **Kategori** dan **Produk** dengan fitur **search** dan **filter** menggunakan Spring Boot 3.

---

## Tech

- **Java 17**
- **Spring Boot 3.2**
- **Spring Data JPA**
- **Lombok**
- **Maven**

---

## Struktur Project

```
src/main/java/com/example/kategori_produk/
├── KategoriProdukApplication.java   # Main class
├── DataSeeder.java                  # Data awal otomatis
├── controller/
│   ├── KategoriController.java
│   └── ProdukController.java
├── service/
│   ├── KategoriService.java
│   └── ProdukService.java
├── repository/
│   ├── KategoriRepository.java
│   └── ProdukRepository.java
├── entity/
│   ├── Kategori.java
│   └── Produk.java
├── dto/
│   ├── ApiResponse.java
│   ├── KategoriDto.java
│   └── ProdukDto.java
└── exception/
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

---

## Cara Menjalankan

### Prerequisites
- Java 17+
- Maven 3.8+

### Run
```bash
# Clone repo
git clone <url-repo>
cd kategori-produk

# Run aplikasi
mvn spring-boot:run
```

Aplikasi berjalan di: `http://localhost:8080`

H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:kategori_produk_db`
- Username: `sa`
- Password: *(kosong)*

---
