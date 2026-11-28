public class Pelanggan {
    private final String nama;
    private final String alamat;
    private final boolean member;

    public Pelanggan(String nama, String alamat, boolean member) {
        this.nama = nama;
        this.alamat = alamat;
        this.member = member;
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public boolean isMember() {
        return member;
    }
}
