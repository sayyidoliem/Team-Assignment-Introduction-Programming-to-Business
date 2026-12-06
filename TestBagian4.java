import java.util.ArrayList;
import java.util.List;

public class TestBagian4 {
    public static void main(String[] args) {
        List<Produk> katalog = new ArrayList<>();
        katalog.add(new Produk("P001", "Teh Botol", "Minuman", 5000, 12));
        katalog.add(new Produk("P002", "Roti Gandum", "Makanan", 12000, 6));
        katalog.add(new Produk("P003", "Kopi Susu", "Minuman", 15000, 8));
        katalog.add(new Produk("P004", "Sabun Mandi", "Kebutuhan", 8000, 20));

        Laporan laporan = new Laporan();
        List<DummyTransaksi> riwayatTransaksi = new ArrayList<>();

        try {
            DummyTransaksi trx1 = new DummyTransaksi("TRX-001", "TUNAI", 10, 50000);
            trx1.tambahItem(katalog.get(0), 4);
            trx1.tambahItem(katalog.get(1), 2);
            riwayatTransaksi.add(trx1);
            laporan.cetakStruk(trx1);

            DummyTransaksi trx2 = new DummyTransaksi("TRX-002", "TRANSFER", 0, 0);
            trx2.tambahItem(katalog.get(2), 5);
            riwayatTransaksi.add(trx2);
            laporan.cetakStruk(trx2);

            System.out.println();
            laporan.tampilRingkasanHarian(riwayatTransaksi);
            laporan.tampilStokMenipis(katalog);
            laporan.tampilTop3Terlaris(katalog);

            DummyTransaksi trxGagal = new DummyTransaksi("TRX-003", "TUNAI", 0, 100000);
            trxGagal.tambahItem(katalog.get(1), 99);
        } catch (StokTidakCukupException e) {
            System.out.println("\n[Exception Tertangkap] " + e.getMessage());
        }
    }
}