public class ItemKeranjang {
    private final Produk produk;
    private int jumlah;

    public ItemKeranjang(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public void setJumlah(int jumlah) {
        if (jumlah > 0)
            this.jumlah = jumlah;
    }

    public double hitungSubtotal() {
        return produk.getHarga() * jumlah;
    }

    public Produk getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }
}
