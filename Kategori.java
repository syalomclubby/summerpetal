import java.util.ArrayList;
import java.util.List;

public class Kategori {
    private int idKategori;
    private String namaKategori;
    private List<Produk> daftarProduk;

    public Kategori(String namaKategori) {
        this.namaKategori = namaKategori;
        this.daftarProduk = new ArrayList<>();
    }

    public void tambahProduk(Produk produk) {
        daftarProduk.add(produk);
    }
}