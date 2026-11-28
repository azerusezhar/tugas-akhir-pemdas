public class Produk {
    private final String nama;
    private final double harga;
    private int stok;

    public Produk(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = Math.max(0, harga);
        this.stok = Math.max(0, stok);
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > stok)
            return false;
        stok -= jumlah;
        return true;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0)
            stok += jumlah;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }
}
