public class Keranjang {
    private static final int maksItem = 20;
    private static final double batasDiskon = 500000;
    private static final double batasGratisOngkir = 300000;
    private static final double tarifDasar = 15000;

    private final Pelanggan pelanggan;
    private final ItemKeranjang[] daftarItem = new ItemKeranjang[maksItem];
    private int jumlahItem = 0;

    public Keranjang(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    private int cariIndeks(Produk produk) {
        for (int i = 0; i < jumlahItem; i++) {
            if (daftarItem[i].getProduk() == produk)
                return i;
        }
        return -1;
    }

    public boolean tambah(Produk produk, int jumlah) {
        if (produk == null || jumlah <= 0)
            return false;
        int indeks = cariIndeks(produk);
        if (indeks == -1 && jumlahItem >= maksItem)
            return false;
        if (!produk.kurangiStok(jumlah))
            return false;

        if (indeks >= 0) {
            ItemKeranjang item = daftarItem[indeks];
            item.setJumlah(item.getJumlah() + jumlah);
        } else {
            daftarItem[jumlahItem++] = new ItemKeranjang(produk, jumlah);
        }
        return true;
    }

    public boolean ubahJumlah(int nomor, int jumlahBaru) {
        int indeks = nomor - 1;
        if (indeks < 0 || indeks >= jumlahItem || jumlahBaru < 0)
            return false;
        if (jumlahBaru == 0)
            return hapus(nomor);

        ItemKeranjang item = daftarItem[indeks];
        int selisih = jumlahBaru - item.getJumlah();
        if (selisih > 0 && !item.getProduk().kurangiStok(selisih))
            return false;
        if (selisih < 0)
            item.getProduk().tambahStok(-selisih);
        item.setJumlah(jumlahBaru);
        return true;
    }

    public boolean hapus(int nomor) {
        if (nomor < 1 || nomor > jumlahItem) {
            return false;
        }
    
        int indeks = nomor - 1;
    
        ItemKeranjang item = daftarItem[indeks];
        item.getProduk().tambahStok(item.getJumlah());
    
        for (int i = indeks; i < jumlahItem - 1; i++) {
            daftarItem[i] = daftarItem[i + 1];
        }
    
        jumlahItem--;
        daftarItem[jumlahItem] = null;
    
        return true;
    }
    
    public double hitungSubtotal() {
        return hitungSubtotal(0);
    }

    private double hitungSubtotal(int indeks) {
        if (indeks >= jumlahItem)
            return 0;
        return daftarItem[indeks].hitungSubtotal() + hitungSubtotal(indeks + 1);
    }

    public double hitungDiskon() {
        double subtotal = hitungSubtotal();
        double persen = subtotal >= batasDiskon ? 0.10 : 0;
        if (pelanggan.isMember())
            persen += 0.05;
        return subtotal * persen;
    }

    public double hitungOngkir() {
        return hitungSubtotal() >= batasGratisOngkir ? 0 : tarifDasar;
    }

    public double hitungTotal() {
        return hitungSubtotal() - hitungDiskon() + hitungOngkir();
    }

    public boolean isKosong() {
        return jumlahItem == 0;
    }

    public String buatDaftarItem() {
        if (isKosong())
            return "(keranjang kosong)";
        String hasil = "";
        for (int i = 0; i < jumlahItem; i++) {
            ItemKeranjang item = daftarItem[i];
            hasil += (i + 1) + ". " + item.getProduk().getNama() + " x "
                    + item.getJumlah() + "    Rp " + Math.round(item.hitungSubtotal()) + "\n";
        }
        return hasil;
    }

    public void tampilkanDaftarItem() {
        if (isKosong()) {
            System.out.println("(keranjang kosong)");
            return;
        }
        for (int i = 0; i < jumlahItem; i++) {
            ItemKeranjang item = daftarItem[i];
            System.out.printf("%-3d%-12s x%-2d Rp %,10.0f%n",
                    i + 1, item.getProduk().getNama(), item.getJumlah(), item.hitungSubtotal());
        }
    }

    public void buatStruk() {
        System.out.println("========== STRUK TOKOKU ==========");
        System.out.println("Pelanggan : " + pelanggan.getNama());
        System.out.println("Alamat    : " + pelanggan.getAlamat());
        System.out.println("----------------------------------");
        tampilkanDaftarItem();
        System.out.println("----------------------------------");
        System.out.println("Subtotal : Rp " + Math.round(hitungSubtotal()));
        System.out.println("Diskon   : Rp " + Math.round(hitungDiskon()));
        System.out.println("Ongkir   : Rp " + Math.round(hitungOngkir()));
        System.out.println("TOTAL    : Rp " + Math.round(hitungTotal()));
        System.out.println("==================================");
    }

    public void kosongkan() {
        for (int i = 0; i < jumlahItem; i++)
            daftarItem[i] = null;
        jumlahItem = 0;
    }

}
