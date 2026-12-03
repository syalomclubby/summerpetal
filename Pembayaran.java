import java.time.LocalDateTime;

public class Pembayaran {
    private int idPembayaran;
    private Pesanan pesanan;
    private MetodePembayaran metodePembayaran;
    private double jumlahBayar;
    private LocalDateTime tanggalBayar;
    private String buktiBayarUrl;
    private StatusPembayaran statusPembayaran;

    public Pembayaran(Pesanan pesanan,
                      MetodePembayaran metodePembayaran,
                      double jumlahBayar) {
        this.pesanan = pesanan;
        this.metodePembayaran = metodePembayaran;
        this.jumlahBayar = jumlahBayar;
        this.tanggalBayar = LocalDateTime.now();
        this.statusPembayaran = StatusPembayaran.BELUM_BAYAR;
    }

    public void catatPembayaran() {
        this.tanggalBayar = LocalDateTime.now();
    }

    public void perbaruiStatusPembayaran(
            StatusPembayaran statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }
}