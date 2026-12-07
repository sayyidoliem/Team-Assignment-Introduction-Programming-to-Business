import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class ProdukManager {
    private final ArrayList<Produk> daftarProduk;

    public ProdukManager() {
        this.daftarProduk = new ArrayList<>();
    }

    public void tambahProduk(Produk produk) {
        if (produk == null) {
            throw new IllegalArgumentException("Produk tidak boleh null.");
        }
        if (produk.getId() == null || produk.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("ID produk tidak boleh kosong.");
        }
        if (cariProdukBerdasarkanIdInternal(produk.getId()) != null) {
            throw new IllegalArgumentException(
                    "Produk dengan ID " + produk.getId() + " sudah terdaftar.");
        }
        daftarProduk.add(produk);
    }

    public void tampilkanSemuaProduk() {
        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk yang terdaftar.");
            return;
        }

        System.out.println("=== DAFTAR PRODUK ===");
        for (Produk produk : daftarProduk) {
            System.out.println(produk);
        }
    }

    public ArrayList<Produk> cariProdukBerdasarkanNama(String kataKunci) {
        return cariProduk(kataKunci, true);
    }

    public ArrayList<Produk> cariProdukBerdasarkanKategori(String kataKunci) {
        return cariProduk(kataKunci, false);
    }

    public Produk cariProdukBerdasarkanId(String id)
            throws ProdukTidakDitemukanException {
        Produk produk = cariProdukBerdasarkanIdInternal(id);
        if (produk == null) {
            throw new ProdukTidakDitemukanException(
                    "Produk dengan ID " + id + " tidak ditemukan.");
        }
        return produk;
    }

    /** Mengganti stok saat ini dengan jumlah stok baru. */
    public void updateStok(String id, int stokBaru)
            throws ProdukTidakDitemukanException {
        if (stokBaru < 0) {
            throw new IllegalArgumentException("Stok tidak boleh kurang dari 0.");
        }
        cariProdukBerdasarkanId(id).setStok(stokBaru);
    }

    public List<Produk> getDaftarProduk() {
        return Collections.unmodifiableList(daftarProduk);
    }

    private ArrayList<Produk> cariProduk(String kataKunci, boolean berdasarkanNama) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            throw new IllegalArgumentException("Kata kunci pencarian tidak boleh kosong.");
        }

        String kataKunciNormal = kataKunci.trim().toLowerCase(Locale.ROOT);
        ArrayList<Produk> hasil = new ArrayList<>();
        for (Produk produk : daftarProduk) {
            String nilai = berdasarkanNama
                    ? produk.getNama()
                    : produk.getKategori();
            if (nilai.toLowerCase(Locale.ROOT).contains(kataKunciNormal)) {
                hasil.add(produk);
            }
        }
        return hasil;
    }

    private Produk cariProdukBerdasarkanIdInternal(String id) {
        if (id == null) {
            return null;
        }
        for (Produk produk : daftarProduk) {
            if (produk.getId() != null && produk.getId().equalsIgnoreCase(id.trim())) {
                return produk;
            }
        }
        return null;
    }
}
