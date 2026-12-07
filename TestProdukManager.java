import java.util.ArrayList;

public class TestProdukManager {
    public static void main(String[] args) throws ProdukTidakDitemukanException {
        ProdukManager manager = new ProdukManager();
        manager.tambahProduk(new Produk("P001", "Teh Botol", "Minuman", 5000, 12));
        manager.tambahProduk(new Produk("P002", "Roti Gandum", "Makanan", 12000, 6));
        manager.tambahProduk(new Produk("P003", "Kopi Susu", "Minuman", 15000, 8));

        ArrayList<Produk> hasilNama = manager.cariProdukBerdasarkanNama("teh");
        periksa(hasilNama.size() == 1
                && hasilNama.get(0).getId().equals("P001"),
                "Pencarian nama tidak menghasilkan produk yang benar.");

        ArrayList<Produk> hasilKategori =
                manager.cariProdukBerdasarkanKategori("MINUMAN");
        periksa(hasilKategori.size() == 2,
                "Pencarian kategori tidak menghasilkan dua produk.");

        manager.updateStok("P002", 15);
        periksa(manager.cariProdukBerdasarkanId("P002").getStok() == 15,
                "Update stok tidak berhasil.");

        try {
            manager.cariProdukBerdasarkanId("P999");
            throw new AssertionError("Produk yang tidak ada seharusnya menghasilkan exception.");
        } catch (ProdukTidakDitemukanException e) {
            System.out.println("Exception produk tidak ditemukan berhasil diuji.");
        }

        System.out.println("Semua pengujian ProdukManager berhasil.");
        manager.tampilkanSemuaProduk();
    }

    private static void periksa(boolean kondisi, String pesan) {
        if (!kondisi) {
            throw new AssertionError(pesan);
        }
    }
}
