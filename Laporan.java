import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class Laporan {
    private static final Locale LOCALE_ID = new Locale("id", "ID");

    private String formatRupiah(double nilai) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(LOCALE_ID);
        formatter.setMaximumFractionDigits(0);
        return formatter.format(nilai);
    }

    public void tampilRingkasanHarian(List<DummyTransaksi> daftarTransaksi) {
        System.out.println("=== RINGKASAN HARIAN ===");
        if (daftarTransaksi == null || daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi hari ini.");
            return;
        }

        int jumlahTransaksi = daftarTransaksi.size();
        int totalItemTerjual = 0;
        double totalPendapatan = 0;
        double totalTunai = 0;
        double totalTransfer = 0;

        for (DummyTransaksi trx : daftarTransaksi) {
            totalPendapatan += trx.getTotalAkhir();
            if ("TUNAI".equalsIgnoreCase(trx.getMetodePembayaran())) {
                totalTunai += trx.getTotalAkhir();
            } else if ("TRANSFER".equalsIgnoreCase(trx.getMetodePembayaran())) {
                totalTransfer += trx.getTotalAkhir();
            }
            for (DummyItem item : trx.getItems()) {
                totalItemTerjual += item.getJumlah();
            }
        }

        System.out.println("Jumlah Transaksi : " + jumlahTransaksi);
        System.out.println("Total Item Terjual : " + totalItemTerjual + " unit");
        System.out.println("Total Tunai        : " + formatRupiah(totalTunai));
        System.out.println("Total Transfer     : " + formatRupiah(totalTransfer));
        System.out.println("Total Pendapatan   : " + formatRupiah(totalPendapatan));
    }

    public void tampilStokMenipis(List<Produk> daftarProduk) {
        System.out.println("\n=== PRODUK STOK KURANG DARI 10 ===");
        if (daftarProduk == null || daftarProduk.isEmpty()) {
            System.out.println("Data produk kosong.");
            return;
        }

        boolean adaStokMenipis = false;
        for (Produk p : daftarProduk) {
            if (p.getStok() < 10) {
                System.out.println("- [" + p.getId() + "] " + p.getNama()
                        + " (" + p.getKategori() + ") | Stok: " + p.getStok()
                        + " | Harga: " + formatRupiah(p.getHarga()));
                adaStokMenipis = true;
            }
        }

        if (!adaStokMenipis) {
            System.out.println("Semua produk memiliki stok 10 atau lebih.");
        }
    }

    public void tampilTop3Terlaris(List<Produk> daftarProduk) {
        System.out.println("\n=== TOP 3 PRODUK TERLARIS ===");
        if (daftarProduk == null || daftarProduk.isEmpty()) {
            System.out.println("Data produk kosong.");
            return;
        }

        List<Produk> salinan = new ArrayList<>(daftarProduk);
        salinan.sort(Comparator.comparingInt(Produk::getJumlahTerjual).reversed());

        int batas = Math.min(3, salinan.size());
        for (int i = 0; i < batas; i++) {
            Produk p = salinan.get(i);
            System.out.println((i + 1) + ". " + p.getNama()
                    + " | Terjual: " + p.getJumlahTerjual() + " unit"
                    + " | Harga: " + formatRupiah(p.getHarga()));
        }
    }

    public void cetakStruk(DummyTransaksi trx) {
        if (trx == null) {
            System.out.println("Data transaksi tidak tersedia.");
            return;
        }

        System.out.println("\n==========================================");
        System.out.println("           STRUK TOKO RETAIL");
        System.out.println("==========================================");
        System.out.println("Kode Transaksi : " + trx.getKodeTransaksi());
        System.out.println("Metode Bayar   : " + trx.getMetodePembayaran());
        System.out.println("------------------------------------------");

        for (DummyItem item : trx.getItems()) {
            String nama = item.getProduk().getNama();
            int qty = item.getJumlah();
            double harga = item.getProduk().getHarga();
            double subtotal = item.getSubtotal();
            System.out.printf("%s%n  %d x %s = %s%n",
                    nama, qty, formatRupiah(harga), formatRupiah(subtotal));
        }

        System.out.println("------------------------------------------");
        System.out.println("Subtotal       : " + formatRupiah(trx.getSubtotalKotor()));
        System.out.println("Diskon         : -" + formatRupiah(trx.getNominalDiskon()));
        System.out.println("Total Bayar    : " + formatRupiah(trx.getTotalAkhir()));

        if ("TUNAI".equalsIgnoreCase(trx.getMetodePembayaran())) {
            System.out.println("Uang Tunai     : " + formatRupiah(trx.getUangDibayar()));
            System.out.println("Kembalian      : " + formatRupiah(trx.getKembalian()));
        }
        System.out.println("==========================================");
        System.out.println("      Terima kasih telah berbelanja!");
        System.out.println("==========================================");
    }
}