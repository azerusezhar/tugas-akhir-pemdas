public class Katalog {
    private final Produk[] produk;

    public Katalog() {
        produk = new Produk[] {
                new Produk("Buku Tulis", 5000, 50),
                new Produk("Pulpen", 3500, 100),
                new Produk("Tas Ransel", 150000, 10),
                new Produk("Botol Minum", 45000, 20),
                new Produk("Headset", 120000, 8),
                new Produk("Mouse", 85000, 15)
        };
    }

    public Produk cariProduk(String nama) {
        if (nama == null)
            return null;
        for (Produk p : produk) {
            if (p.getNama().equalsIgnoreCase(nama))
                return p;
        }
        return null;
    }

    public void tampilkanDaftarProduk() {
        System.out.printf("%-4s%-16s%14s%8s%n", "No", "Nama", "Harga", "Stok");
        for (int i = 0; i < produk.length; i++) {
            Produk item = produk[i];
            System.out.printf("%-4d%-16sRp %,11.0f%8d%n",
                    i + 1, item.getNama(), item.getHarga(), item.getStok());
        }
    }
}
