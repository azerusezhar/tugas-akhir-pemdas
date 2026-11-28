public class RiwayatPembelian {
    private final String[] daftarRiwayat = new String[100];
    private int jumlahRiwayat = 0;

    public boolean tambahRiwayat(String struk) {
        if (struk == null || jumlahRiwayat >= daftarRiwayat.length) {
            return false;
        }
        daftarRiwayat[jumlahRiwayat] = struk;
        jumlahRiwayat++;
        return true;
    }

    public void tampilkanDaftarRiwayat() {
        if (jumlahRiwayat == 0) {
            System.out.println("Belum ada riwayat pembelian.");
            return;
        }

        System.out.println("===== RIWAYAT PEMBELIAN =====");
        for (int i = 0; i < jumlahRiwayat; i++) {
            System.out.println("\nTransaksi #" + (i + 1));
            System.out.println(daftarRiwayat[i]);
        }
        System.out.println("\nTotal transaksi: " + jumlahRiwayat);
    }
}
