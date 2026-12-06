/**
 * Kelas Produk: menyimpan data satu barang di Toko Retail (TR).
 * Field dibuat private (enkapsulasi), diakses lewat getter dan setter.
 */
public class Produk {

    // Data produk
    private String id;          // contoh: "P001"
    private String nama;        // contoh: "Teh Botol"
    private String kategori;    // contoh: "Minuman"
    private double harga;       // harga per unit, contoh: 5000
    private int stok;           // jumlah stok saat ini
    private int jumlahTerjual;  // total unit terjual (untuk laporan 3 terlaris)

    // Constructor: dipanggil saat membuat produk baru
    public Produk(String id, String nama, String kategori, double harga, int stok) {
        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
        this.jumlahTerjual = 0; // produk baru belum ada yang terjual
    }

    // Getter: untuk membaca data
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }
    public int getJumlahTerjual() { return jumlahTerjual; }

    // Setter: untuk mengubah data
    public void setNama(String nama) { this.nama = nama; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public void setHarga(double harga) { this.harga = harga; }
    public void setStok(int stok) { this.stok = stok; }

    // Dipanggil saat ada penjualan: stok berkurang, jumlah terjual bertambah
    public void kurangiStok(int jumlah) {
        this.stok -= jumlah;
        this.jumlahTerjual += jumlah;
    }

    // Untuk menampilkan info produk di layar
    @Override
    public String toString() {
        return id + " | " + nama + " | " + kategori
                + " | Rp" + harga + " | Stok: " + stok;
    }
}
