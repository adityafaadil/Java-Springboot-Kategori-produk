# 🛒 Spring Boot - Manajemen Kategori & Produk

Aplikasi REST API sederhana untuk manajemen **Kategori** dan **Produk** dengan fitur **search** dan **filter** menggunakan Spring Boot 3.

---

## 🚀 Teknologi

- **Java 17**
- **Spring Boot 3.2**
- **Spring Data JPA**
- **H2 Database** (in-memory, bisa diganti MySQL)
- **Lombok**
- **Maven**

---

## 📁 Struktur Project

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

## ▶️ Cara Menjalankan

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

## 🔧 Ganti ke MySQL

Edit `src/main/resources/application.properties`:

```properties
# Comment H2, uncomment MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/kategori_produk_db?useSSL=false&serverTimezone=Asia/Jakarta
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

Uncomment dependency MySQL di `pom.xml`.

---

## 📡 API Endpoints

### Kategori

| Method | Endpoint | Deskripsi |
|--------|----------|-----------|
| GET | `/api/kategori` | Ambil semua kategori (dengan search & pagination) |
| GET | `/api/kategori/{id}` | Ambil kategori by ID |
| POST | `/api/kategori` | Buat kategori baru |
| PUT | `/api/kategori/{id}` | Update kategori |
| DELETE | `/api/kategori/{id}` | Hapus kategori |

### Produk

| Method | Endpoint | Deskripsi |
|--------|----------|-----------|
| GET | `/api/produk` | Ambil semua produk (dengan search & filter) |
| GET | `/api/produk/{id}` | Ambil produk by ID |
| POST | `/api/produk` | Buat produk baru |
| PUT | `/api/produk/{id}` | Update produk |
| DELETE | `/api/produk/{id}` | Hapus produk |

---

## 🔍 Fitur Search & Filter Produk

`GET /api/produk` mendukung query parameter berikut:

| Parameter | Tipe | Deskripsi |
|-----------|------|-----------|
| `keyword` | String | Cari berdasarkan nama atau deskripsi |
| `kategoriId` | Long | Filter berdasarkan ID kategori |
| `hargaMin` | BigDecimal | Filter harga minimum |
| `hargaMax` | BigDecimal | Filter harga maksimum |
| `isAktif` | Boolean | Filter berdasarkan status aktif |
| `page` | int | Halaman (default: 0) |
| `size` | int | Jumlah per halaman (default: 10) |
| `sortBy` | String | Kolom sorting (default: id) |
| `sortDir` | String | Arah sorting: asc/desc (default: asc) |

### Contoh Request

```bash
# Cari produk "laptop"
GET /api/produk?keyword=laptop

# Filter produk kategori ID 1
GET /api/produk?kategoriId=1

# Filter harga 100rb - 500rb
GET /api/produk?hargaMin=100000&hargaMax=500000

# Produk aktif saja, sort harga turun
GET /api/produk?isAktif=true&sortBy=harga&sortDir=desc

# Kombinasi semua filter
GET /api/produk?keyword=kaos&kategoriId=2&hargaMax=200000&isAktif=true&page=0&size=5
```

---

## 📝 Contoh Request Body

### Buat Kategori
```json
POST /api/kategori
{
  "nama": "Olahraga",
  "deskripsi": "Peralatan dan perlengkapan olahraga"
}
```

### Buat Produk
```json
POST /api/produk
{
  "nama": "Raket Badminton Yonex",
  "deskripsi": "Raket badminton ringan dan kuat",
  "harga": 450000,
  "stok": 20,
  "isAktif": true,
  "kategoriId": 1
}
```

---

## 📤 Format Response

Semua endpoint mengembalikan format standar:

```json
{
  "success": true,
  "message": "Berhasil mengambil data produk",
  "data": {
    "content": [...],
    "totalElements": 8,
    "totalPages": 1,
    "size": 10,
    "number": 0
  }
}
```

---

## 👨‍💻 Author

Dibuat dengan ❤️ menggunakan Spring Boot
