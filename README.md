# Sistem Manajemen Toko Retail

Aplikasi konsol Java untuk membantu pengelolaan produk, transaksi penjualan, dan laporan toko retail. Proyek ini dibuat untuk memenuhi Tugas Kelompok 1 Minggu 3 Sesi 4.

## Kebutuhan

- JDK 8 atau lebih baru
- Terminal atau Command Prompt

## Menjalankan dan Menguji

Buka terminal di folder proyek, lalu kompilasi seluruh file:

```powershell
javac *.java
```

Jalankan pengujian pengelolaan produk:

```powershell
java TestProdukManager
```

Jalankan demonstrasi laporan dan struk:

```powershell
java TestBagian4
```

Kedua program uji menggunakan data produk contoh dan mencetak hasilnya di konsol. `TestProdukManager` menguji penambahan produk, pencarian nama dan kategori, perubahan stok, serta kondisi produk tidak ditemukan. `TestBagian4` mendemonstrasikan struk, ringkasan penjualan, stok menipis, produk terlaris, dan penanganan stok tidak cukup.

## Fitur dan Kelas

| Kelas | Tanggung jawab |
|---|---|
| `Produk` | Menyimpan ID, nama, kategori (`String`), harga (`double`), stok (`int`), dan jumlah terjual (`int`). Menyediakan getter/setter, `kurangiStok(int)`, dan `toString()`. |
| `ProdukManager` | Mengelola katalog menggunakan `ArrayList<Produk>`. Dapat menambah dan menampilkan produk, mencari berdasarkan nama/kategori/ID, serta menetapkan stok baru. Pencarian nama dan kategori tidak membedakan huruf besar-kecil. |
| `Transaksi` | Mengelola keranjang dengan beberapa `ItemTransaksi`, menghitung subtotal dan diskon, memproses pembayaran tunai/transfer, memperbarui stok setelah pembayaran, dan mencetak struk. Diskon 5% berlaku mulai Rp100.000 dan 10% mulai Rp500.000. |
| `ItemTransaksi` | Menyimpan produk, jumlah, dan harga satuan saat item dimasukkan ke transaksi, serta menghitung subtotal item. |
| `Laporan` | Menampilkan ringkasan transaksi, produk dengan stok kurang dari 10, tiga produk terlaris, dan struk. |
| `DummyItem`, `DummyTransaksi` | Data transaksi sederhana yang digunakan oleh demonstrasi `Laporan` pada `TestBagian4`. |
| `ProdukTidakDitemukanException` | Exception untuk pencarian produk berdasarkan ID yang tidak ditemukan. |
| `StokTidakCukupException` | Exception untuk kondisi jumlah pembelian melebihi stok. |
| `TestProdukManager`, `TestBagian4` | Program demonstrasi dan pengujian manual untuk kelas-kelas terkait. |

## Contoh Skenario Uji

1. Cari produk dengan kata kunci `teh`; hasilnya memuat produk “Teh Botol”.
2. Cari kategori `MINUMAN`; hasilnya memuat produk berkategori “Minuman”, tanpa dipengaruhi kapitalisasi.
3. Tetapkan stok produk `P002` menjadi `15`; stok yang ditampilkan kemudian menjadi 15.
4. Cari ID `P999`; program uji menangkap `ProdukTidakDitemukanException`.
5. Pada `TestBagian4`, pembelian melebihi stok memunculkan `StokTidakCukupException`.

## Catatan Integrasi

Kelas-kelas fitur dan program demonstrasi tersedia, tetapi proyek ini belum memiliki kelas `Main` dengan menu kasir interaktif. Selain itu, `Laporan` saat ini menggunakan `DummyTransaksi` untuk ringkasan transaksi dan cetak struk; integrasi laporan dengan kelas `Transaksi` perlu dilakukan saat penggabungan aplikasi. Tambahkan screenshot hasil eksekusi program pada dokumen pengumpulan sesuai rubrik tugas.
