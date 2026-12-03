public class DetailPesanan {
    private Pesanan pesanan;
    private Produk produk;
    private int jumlah;
    private double hargaSatuan;
    private double subtotal;

    public DetailPesanan(Pesanan pesanan, Produk produk, int jumlah) {
        this.pesanan = pesanan;
        this.produk = produk;
        this.jumlah = jumlah;
        this.hargaSatuan = produk.getHarga();
        this.subtotal = hitungSubtotal();
    }

    public double hitungSubtotal() {
        return hargaSatuan * jumlah;
    }

    public void ubahJumlah(int jumlah) {
        this.jumlah = jumlah;
        this.subtotal = hitungSubtotal();
    }
}