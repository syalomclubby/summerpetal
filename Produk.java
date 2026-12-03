public class Produk {
    private int idProduk;
    private String namaProduk;
    private String deskripsi;
    private double harga;
    private String gambarUrl;
    private Kategori kategori;

    public Produk(String namaProduk, String deskripsi,
                  double harga, Kategori kategori) {
        this.namaProduk = namaProduk;
        this.deskripsi = deskripsi;
        this.harga = harga;
        this.kategori = kategori;
    }

    public double getHarga() {
        return harga;
    }

    public void tampilkanInfo() {
        System.out.println(namaProduk + " - " + harga);
    }
}