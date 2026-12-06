public class ItemTransaksi {
    private Produk produk;
    private int jumlah;
    private double hargaSatuan;

    public ItemTransaksi(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
        this.hargaSatuan = produk.getHarga();
    }

    // Getter
    public Produk getProduk() { return produk; }
    public int getJumlah() { return jumlah; }
    public double getHargaSatuan() { return hargaSatuan; }

    // Setter
    public void setJumlah(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0.");
        }
        this.jumlah = jumlah;
    }

    public double getSubtotal() {
        return hargaSatuan * jumlah;
    }
}
