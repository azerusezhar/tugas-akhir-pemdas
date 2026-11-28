import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Katalog katalog = new Katalog();
        RiwayatPembelian riwayatPembelian = new RiwayatPembelian();

        System.out.println("=== Selamat datang di Toko ===");
        System.out.print("Nama pelanggan : ");
        String nama = input.nextLine();

        System.out.print("Alamat         : ");
        String alamat = input.nextLine();

        System.out.print("Member? (y/n)  : ");
        boolean member = input.nextLine().equalsIgnoreCase("y");

        Pelanggan pelanggan = new Pelanggan(nama, alamat, member);
        Keranjang keranjang = new Keranjang(pelanggan);

        int pilihan;

        do {
            tampilMenu();

            System.out.print("Pilihan: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tampilKatalog(katalog);
                    break;
                case 2:
                    prosesTambah(input, katalog, keranjang);
                    break;
                case 3:
                    lihatKeranjang(keranjang);
                    break;
                case 4:
                    prosesKelolaKeranjang(input, keranjang);
                    break;
                case 5:
                    prosesCheckout(input, keranjang, riwayatPembelian);
                    break;
                case 6:
                    riwayatPembelian.tampilkanDaftarRiwayat();
                    break;
                case 0:
                    System.out.println("Terima kasih, " + pelanggan.getNama() + "!");
                    break;

                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }

        } while (pilihan != 0);

        input.close();
    }

    private static void tampilMenu() {
        System.out.println("\n===== MENU TOKOKU =====");
        System.out.println("1. Lihat katalog");
        System.out.println("2. Tambah ke keranjang");
        System.out.println("3. Lihat keranjang");
        System.out.println("4. Kelola keranjang");
        System.out.println("5. Checkout");
        System.out.println("6. Riwayat pembelian");
        System.out.println("0. Keluar");
    }

    private static void tampilKatalog(Katalog katalog) {
        System.out.println();
        katalog.tampilkanDaftarProduk();
    }

    private static void lihatKeranjang(Keranjang keranjang) {
        System.out.println();
        keranjang.tampilkanDaftarItem();
    }

    private static void prosesTambah(Scanner input, Katalog katalog, Keranjang keranjang) {
        tampilKatalog(katalog);

        System.out.print("Nama produk: ");
        String namaProduk = input.nextLine();

        Produk produk = katalog.cariProduk(namaProduk);

        if (produk == null) {
            System.out.println("[!] Produk tidak ditemukan.");
            return;
        }

        System.out.print("Jumlah: ");
        int jumlah = input.nextInt();
        input.nextLine();

        if (keranjang.tambah(produk, jumlah)) {
            System.out.println(jumlah + " " + produk.getNama() + " masuk keranjang.");
        } else {
            System.out.println("[!] Jumlah tidak valid, stok kurang, atau keranjang penuh.");
        }
    }

    private static void prosesKelolaKeranjang(Scanner input, Keranjang keranjang) {
        lihatKeranjang(keranjang);

        if (keranjang.isKosong()) {
            return;
        }

        System.out.print("Pilih nomor barang: ");
        int nomor = input.nextInt();
        input.nextLine();

        System.out.print("Jumlah baru (0 untuk hapus): ");
        int jumlah = input.nextInt();
        input.nextLine();

        if (keranjang.ubahJumlah(nomor, jumlah)) {
            if (jumlah == 0) {
                System.out.println("Barang berhasil dihapus.");
            } else {
                System.out.println("Jumlah barang berhasil diubah.");
            }
        } else {
            System.out.println("[!] Nomor atau jumlah tidak valid, atau stok tidak cukup.");
        }
    }

    private static void prosesCheckout(
            Scanner input,
            Keranjang keranjang,
            RiwayatPembelian riwayatPembelian) {

        if (keranjang.isKosong()) {
            System.out.println("[!] Keranjang masih kosong.");
            return;
        }

        keranjang.buatStruk();

        System.out.print("Konfirmasi pembelian (y/n): ");
        String konfirmasi = input.nextLine();

        if (konfirmasi.equalsIgnoreCase("y")) {
            if (riwayatPembelian.tambahRiwayat(keranjang.buatDaftarItem())) {
                keranjang.kosongkan();
                System.out.println("Pembelian berhasil. Terima kasih!");
            } else {
                System.out.println("[!] Riwayat penuh. Pembelian belum diproses.");
            }
        } else {
            System.out.println("Checkout dibatalkan. Barang masih ada di keranjang.");
        }
    }
}