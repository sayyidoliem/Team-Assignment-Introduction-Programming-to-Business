import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DummyTransaksi {
    private final String kodeTransaksi;
    private final String metodePembayaran; // "TUNAI" atau "TRANSFER"
    private final double diskonPersen;     // contoh: 10 berarti diskon 10%
    private final double uangDibayar;
    private final List<DummyItem> items = new ArrayList<>();

    public DummyTransaksi(String kodeTransaksi, String metodePembayaran, double diskonPersen, double uangDibayar) {
        this.kodeTransaksi = kodeTransaksi;
        this.metodePembayaran = metodePembayaran;
        this.diskonPersen = diskonPersen;
        this.uangDibayar = uangDibayar;
    }

    public void tambahItem(Produk produk, int jumlah) throws StokTidakCukupException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah item harus lebih dari 0.");
        }
        if (produk.getStok() < jumlah) {
            throw new StokTidakCukupException(
                "Stok '" + produk.getNama() + "' tidak cukup. Tersedia: " + produk.getStok() + ", diminta: " + jumlah
            );
        }
        produk.kurangiStok(jumlah);
        items.add(new DummyItem(produk, jumlah));
    }

    public String getKodeTransaksi() {
        return kodeTransaksi;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public double getSubtotalKotor() {
        double total = 0;
        for (DummyItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public double getNominalDiskon() {
        return getSubtotalKotor() * (diskonPersen / 100.0);
    }

    public double getTotalAkhir() {
        return getSubtotalKotor() - getNominalDiskon();
    }

    public double getUangDibayar() {
        return uangDibayar;
    }

    public double getKembalian() {
        if ("TUNAI".equalsIgnoreCase(metodePembayaran)) {
            return Math.max(0, uangDibayar - getTotalAkhir());
        }
        return 0;
    }

    public List<DummyItem> getItems() {
        return Collections.unmodifiableList(items);
    }
}