import java.util.ArrayList;
import java.util.List;


public class Transaksi {
    // Aturan diskon 
    private static final double BATAS_DISKON_1 = 100000;
    private static final double BATAS_DISKON_2 = 500000;
    private static final double PERSEN_DISKON_1 = 0.05;
    private static final double PERSEN_DISKON_2 = 0.10;

    private static int counter = 0;  

    private String kodeTransaksi;
    private List<ItemTransaksi> items;
    private String metodePembayaran;  // "TUNAI" atau "TRANSFER"
    private double uangDibayar;
    private boolean selesai;

    public Transaksi() {
        counter++;
        this.kodeTransaksi = "TRX-" + counter;
        this.items = new ArrayList<>();
        this.metodePembayaran = "BELUM DIBAYAR";
        this.uangDibayar = 0;
        this.selesai = false;
    }

    // ---------- item ----------

    /* Menambah produk */
    public void tambahItem(Produk produk, int jumlah) throws StokTidakCukupException {
        if (selesai) {
            throw new IllegalStateException("Transaksi sudah selesai");
        }
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0");
        }

        ItemTransaksi itemAda = cariItem(produk);
        int sudahDiKeranjang = 0;
        if (itemAda != null) {
            sudahDiKeranjang = itemAda.getJumlah();
        }

        if (sudahDiKeranjang + jumlah > produk.getStok()) {
            throw new StokTidakCukupException("Stok '" + produk.getNama()
                    + "' tidak cukup. Tersedia: " + produk.getStok()
                    + ", diminta: " + (sudahDiKeranjang + jumlah));
        }

        if (itemAda != null) {
            itemAda.setJumlah(sudahDiKeranjang + jumlah);
        } else {
            items.add(new ItemTransaksi(produk, jumlah));
        }
    }

    /** Menghapus produk dari keranjang. Mengembalikan true jika ditemukan. */
    public boolean hapusItem(Produk produk) {
        ItemTransaksi item = cariItem(produk);
        if (item == null) {
            return false;
        }
        items.remove(item);
        return true;
    }

    private ItemTransaksi cariItem(Produk produk) {
        for (ItemTransaksi item : items) {
            if (item.getProduk().getId().equals(produk.getId())) {
                return item;
            }
        }
        return null;
    }

    // ---------- Perhitungan ----------

    public double getSubtotalKotor() {
        double total = 0;
        for (ItemTransaksi item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public double getNominalDiskon() {
        double subtotal = getSubtotalKotor();
        if (subtotal >= BATAS_DISKON_2) {
            return subtotal * PERSEN_DISKON_2;
        } else if (subtotal >= BATAS_DISKON_1) {
            return subtotal * PERSEN_DISKON_1;
        } else {
            return 0;
        }
    }

    public double getTotalAkhir() {
        return getSubtotalKotor() - getNominalDiskon();
    }

    // ---------- Pembayaran ----------

    public void bayar(String metode, double uangDiterima) {
        if (selesai) {
            throw new IllegalStateException("Transaksi sudah dibayar.");
        }
        if (items.isEmpty()) {
            throw new IllegalStateException("Keranjang masih kosong.");
        }

        setMetodePembayaran(metode); 

        double total = getTotalAkhir();
        if (metodePembayaran.equals("TUNAI")) {
            if (uangDiterima < total) {
                metodePembayaran = "BELUM DIBAYAR";
                throw new IllegalArgumentException("Uang kurang. Total: "
                        + formatRupiah(total) + ", diterima: " + formatRupiah(uangDiterima));
            }
            this.uangDibayar = uangDiterima;
        } else {
            this.uangDibayar = total;
        }

        for (ItemTransaksi item : items) {
            item.getProduk().kurangiStok(item.getJumlah());
        }
        this.selesai = true;
    }

    public double getKembalian() {
        if (selesai) {
            return uangDibayar - getTotalAkhir();
        }
        return 0;
    }

    // ---------- Struk ----------

    public void cetakStruk() {
        System.out.println("================================================");
        System.out.println("           TOKO RETAIL (TR) - BANDUNG");
        System.out.println("================================================");
        System.out.println("No. Transaksi : " + kodeTransaksi);
        System.out.println("------------------------------------------------");
        for (ItemTransaksi item : items) {
            System.out.println(item.getProduk().getNama());
            System.out.println("  " + item.getJumlah() + " x " + formatRupiah(item.getHargaSatuan())
                    + " = " + formatRupiah(item.getSubtotal()));
        }
        System.out.println("------------------------------------------------");
        System.out.println("Subtotal    : " + formatRupiah(getSubtotalKotor()));
        System.out.println("Diskon      : -" + formatRupiah(getNominalDiskon()));
        System.out.println("TOTAL       : " + formatRupiah(getTotalAkhir()));
        System.out.println("Pembayaran  : " + metodePembayaran);
        if (selesai) {
            System.out.println("Dibayar     : " + formatRupiah(uangDibayar));
            System.out.println("Kembalian   : " + formatRupiah(getKembalian()));
        }
        System.out.println("================================================");
    }

    /** Mengubah angka menjadi rupiah */
    private String formatRupiah(double nilai) {
        return "Rp" + (long) nilai;
    }

    // ---------- Getter & Setter ----------

    public String getKodeTransaksi() { return kodeTransaksi; }
    public String getMetodePembayaran() { return metodePembayaran; }
    public double getUangDibayar() { return uangDibayar; }
    public List<ItemTransaksi> getItems() { return items; }
    public boolean isSelesai() { return selesai; }

    /** Hanya menerima "TUNAI" atau "TRANSFER" */
    public void setMetodePembayaran(String metode) {
        String m = metode.toUpperCase();
        if (m.equals("TUNAI") || m.equals("TRANSFER")) {
            this.metodePembayaran = m;
        } else {
            throw new IllegalArgumentException("Metode pembayaran harus TUNAI atau TRANSFER");
        }
    }
}