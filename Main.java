import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Init By Alvin R
public class Main {
    private static final String GARIS = "================================================";

    private static final Scanner scanner = new Scanner(System.in);
    private static final ProdukManager produkManager = new ProdukManager();
    private static final Laporan laporan = new Laporan();
    // Versi DummyTransaksi dari riwayat (format yang dibutuhkan class Laporan)
    private static final List<DummyTransaksi> riwayatLaporan = new ArrayList<>();

    public static void main(String[] args) {
        isiDataAwal();

        boolean jalan = true;
        while (jalan) {
            System.out.print(
                    "\n" + GARIS +
                    "\n                Aplikasi Kasir" +
                    "\n" + GARIS +
                    "\n1. Manajemen Produk" +
                    "\n2. Transaksi Baru" +
                    "\n3. Laporan" +
                    "\n0. Keluar" +
                    "\nEnter Your Choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    menuProduk();
                    break;
                case "2":
                    menuTransaksi();
                    break;
                case "3":
                    menuLaporan();
                    break;
                case "0":
                    jalan = false;
                    System.out.println("Terima kasih, sampai jumpa!");
                    break;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        }
    }

    // =====================================================================
    // MENU PRODUK (ProdukManager)
    // =====================================================================
    private static void menuProduk() {
        while (true) {
            System.out.print(
                    "\n" + GARIS +
                    "\n                Manajemen Produk" +
                    "\n" + GARIS +
                    "\n1. Tampilkan Semua Produk" +
                    "\n2. Tambah Produk" +
                    "\n3. Cari Produk Berdasarkan Nama" +
                    "\n4. Cari Produk Berdasarkan Kategori" +
                    "\n5. Cari Produk Berdasarkan ID" +
                    "\n6. Update Stok Produk" +
                    "\n0. Kembali" +
                    "\nEnter Your Choice: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        produkManager.tampilkanSemuaProduk();
                        break;
                    case "2":
                        tambahProduk();
                        break;
                    case "3": {
                        String kunci = bacaString("Masukkan nama produk: ");
                        tampilkanHasilCari(produkManager.cariProdukBerdasarkanNama(kunci));
                        break;
                    }
                    case "4": {
                        String kunci = bacaString("Masukkan kategori produk: ");
                        tampilkanHasilCari(produkManager.cariProdukBerdasarkanKategori(kunci));
                        break;
                    }
                    case "5": {
                        String id = bacaString("Masukkan ID produk: ");
                        System.out.println(produkManager.cariProdukBerdasarkanId(id));
                        break;
                    }
                    case "6": {
                        String id = bacaString("Masukkan ID produk: ");
                        int stokBaru = bacaInt("Masukkan stok baru: ");
                        produkManager.updateStok(id, stokBaru);
                        System.out.println("Stok berhasil diperbarui.");
                        break;
                    }
                    case "0":
                        return;
                    default:
                        System.out.println("Invalid Input");
                        break;
                }
            } catch (ProdukTidakDitemukanException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void tambahProduk() {
        String id = bacaString("ID produk       : ");
        String nama = bacaString("Nama produk     : ");
        String kategori = bacaString("Kategori produk : ");
        double harga = bacaDouble("Harga produk    : ");
        int stok = bacaInt("Stok awal       : ");
        produkManager.tambahProduk(new Produk(id, nama, kategori, harga, stok));
        System.out.println("Produk berhasil ditambahkan.");
    }

    private static void tampilkanHasilCari(List<Produk> hasil) {
        if (hasil.isEmpty()) {
            System.out.println("Produk tidak ditemukan.");
            return;
        }
        System.out.println("=== HASIL PENCARIAN ===");
        for (Produk p : hasil) {
            System.out.println(p);
        }
    }

    // =====================================================================
    // MENU TRANSAKSI (Transaksi)
    // =====================================================================
    private static void menuTransaksi() {
        Transaksi trx = new Transaksi();
        System.out.println("Transaksi baru dibuat: " + trx.getKodeTransaksi());

        while (true) {
            System.out.print(
                    "\n" + GARIS +
                    "\n          Transaksi " + trx.getKodeTransaksi() +
                    "\n" + GARIS +
                    "\n1. Tambah Item ke Keranjang" +
                    "\n2. Hapus Item dari Keranjang" +
                    "\n3. Lihat Keranjang (Struk Sementara)" +
                    "\n4. Lihat Total (Subtotal, Diskon, Total Akhir)" +
                    "\n5. Bayar" +
                    "\n0. Batalkan Transaksi & Kembali" +
                    "\nEnter Your Choice: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": {
                        produkManager.tampilkanSemuaProduk();
                        String id = bacaString("Masukkan ID produk: ");
                        Produk produk = produkManager.cariProdukBerdasarkanId(id);
                        int jumlah = bacaInt("Masukkan jumlah: ");
                        trx.tambahItem(produk, jumlah);
                        System.out.println("Item berhasil ditambahkan.");
                        break;
                    }
                    case "2": {
                        String id = bacaString("Masukkan ID produk yang dihapus: ");
                        Produk produk = produkManager.cariProdukBerdasarkanId(id);
                        if (trx.hapusItem(produk)) {
                            System.out.println("Item berhasil dihapus.");
                        } else {
                            System.out.println("Produk tidak ada di keranjang.");
                        }
                        break;
                    }
                    case "3":
                        trx.cetakStruk();
                        break;
                    case "4":
                        System.out.println("Subtotal    : Rp" + (long) trx.getSubtotalKotor());
                        System.out.println("Diskon      : -Rp" + (long) trx.getNominalDiskon());
                        System.out.println("Total Akhir : Rp" + (long) trx.getTotalAkhir());
                        break;
                    case "5":
                        if (prosesBayar(trx)) {
                            return;
                        }
                        break;
                    case "0":
                        System.out.println("Transaksi dibatalkan.");
                        return;
                    default:
                        System.out.println("Invalid Input");
                        break;
                }
            } catch (ProdukTidakDitemukanException | StokTidakCukupException
                     | IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /** Mengembalikan true jika pembayaran berhasil. */
    private static boolean prosesBayar(Transaksi trx) {
        if (trx.getItems().isEmpty()) {
            System.out.println("Keranjang masih kosong.");
            return false;
        }
        System.out.println("Total yang harus dibayar: Rp" + (long) trx.getTotalAkhir());
        System.out.println("Metode pembayaran: 1. TUNAI  2. TRANSFER");
        String pilih = bacaString("Pilih metode: ");
        String metode;
        if (pilih.equals("1") || pilih.equalsIgnoreCase("TUNAI")) {
            metode = "TUNAI";
        } else if (pilih.equals("2") || pilih.equalsIgnoreCase("TRANSFER")) {
            metode = "TRANSFER";
        } else {
            System.out.println("Metode pembayaran tidak valid.");
            return false;
        }

        double uang = 0;
        if (metode.equals("TUNAI")) {
            uang = bacaDouble("Uang diterima: ");
        }

        trx.bayar(metode, uang);
        System.out.println("Pembayaran berhasil!");
        trx.cetakStruk();
        riwayatLaporan.add(konversiKeLaporan(trx));
        return true;
    }

    /**
     * Mengubah Transaksi yang sudah dibayar menjadi DummyTransaksi
     * agar bisa dipakai oleh class Laporan. Digunakan salinan Produk
     * supaya stok produk asli tidak berkurang dua kali.
     */
    private static DummyTransaksi konversiKeLaporan(Transaksi trx) {
        double subtotal = trx.getSubtotalKotor();
        double diskonPersen = subtotal > 0 ? (trx.getNominalDiskon() / subtotal) * 100.0 : 0;
        DummyTransaksi dummy = new DummyTransaksi(
                trx.getKodeTransaksi(), trx.getMetodePembayaran(), diskonPersen, trx.getUangDibayar());

        for (ItemTransaksi item : trx.getItems()) {
            Produk asli = item.getProduk();
            Produk salinan = new Produk(asli.getId(), asli.getNama(), asli.getKategori(),
                    item.getHargaSatuan(), item.getJumlah());
            try {
                dummy.tambahItem(salinan, item.getJumlah());
            } catch (StokTidakCukupException e) {
                // Tidak akan terjadi karena stok salinan = jumlah item
            }
        }
        return dummy;
    }

    // =====================================================================
    // MENU LAPORAN (Laporan)
    // =====================================================================
    private static void menuLaporan() {
        while (true) {
            System.out.print(
                    "\n" + GARIS +
                    "\n                    Laporan" +
                    "\n" + GARIS +
                    "\n1. Ringkasan Harian" +
                    "\n2. Produk Stok Menipis (< 10)" +
                    "\n3. Top 3 Produk Terlaris" +
                    "\n4. Cetak Ulang Struk Transaksi" +
                    "\n0. Kembali" +
                    "\nEnter Your Choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    laporan.tampilRingkasanHarian(riwayatLaporan);
                    break;
                case "2":
                    laporan.tampilStokMenipis(produkManager.getDaftarProduk());
                    break;
                case "3":
                    laporan.tampilTop3Terlaris(produkManager.getDaftarProduk());
                    break;
                case "4":
                    cetakUlangStruk();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        }
    }

    private static void cetakUlangStruk() {
        if (riwayatLaporan.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        System.out.println("=== DAFTAR TRANSAKSI ===");
        for (DummyTransaksi t : riwayatLaporan) {
            System.out.println("- " + t.getKodeTransaksi() + " | " + t.getMetodePembayaran()
                    + " | Rp" + (long) t.getTotalAkhir());
        }
        String kode = bacaString("Masukkan kode transaksi: ");
        for (DummyTransaksi t : riwayatLaporan) {
            if (t.getKodeTransaksi().equalsIgnoreCase(kode)) {
                laporan.cetakStruk(t);
                return;
            }
        }
        System.out.println("Transaksi dengan kode " + kode + " tidak ditemukan.");
    }

    // =====================================================================
    // HELPER INPUT
    // =====================================================================
    private static String bacaString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int bacaInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(bacaString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat.");
            }
        }
    }

    private static double bacaDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(bacaString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    /** Data contoh agar aplikasi bisa langsung dicoba. */
    private static void isiDataAwal() {
        produkManager.tambahProduk(new Produk("P001", "Teh Botol", "Minuman", 5000, 50));
        produkManager.tambahProduk(new Produk("P002", "Indomie Goreng", "Makanan", 3500, 100));
        produkManager.tambahProduk(new Produk("P003", "Roti Tawar", "Makanan", 15000, 8));
        produkManager.tambahProduk(new Produk("P004", "Sabun Mandi", "Kebutuhan Rumah", 4000, 30));
        produkManager.tambahProduk(new Produk("P005", "Kopi Sachet", "Minuman", 2000, 5));
    }
}
