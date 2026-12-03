public class Pelanggan {
    private int idPelanggan;
    private String namaPelanggan;
    private String noWa;
    private String alamat;

    public Pelanggan(String namaPelanggan, String noWa, String alamat) {
        this.namaPelanggan = namaPelanggan;
        this.noWa = noWa;
        this.alamat = alamat;
    }

    public String tampilkanInfo() {
        return namaPelanggan + " - " + noWa + " - " + alamat;
    }
}