public class Admin {
    private int idAdmin;
    private String username;
    private String passwordHash;

    public Admin(String username, String passwordHash) {
        this.username = username;
        this.passwordHash = passwordHash;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username)
                && this.passwordHash.equals(password);
    }

    public Pesanan catatPesanan(Pelanggan pelanggan) {
        return new Pesanan(this, pelanggan);
    }

    public DetailPesanan buatDetailPesanan(
            Pesanan pesanan, Produk produk, int jumlah) {
        return new DetailPesanan(pesanan, produk, jumlah);
    }

    public void tambahProduk(Produk produk) {}
    public void ubahDataProduk(Produk produk) {}
    public void hapusProduk(int idProduk) {}

    public void tambahPelanggan(Pelanggan pelanggan) {}
    public void ubahDataPelanggan(Pelanggan pelanggan) {}
    public void hapusPelanggan(int idPelanggan) {}

    public void kelolaPesanan() {}

    public void catatPembayaran(Pembayaran pembayaran) {}
}