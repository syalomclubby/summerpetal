import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private int idPesanan;
    private String kodePesanan;
    private Admin admin;
    private Pelanggan pelanggan;
    private LocalDateTime tanggalPesan;
    private LocalDate tanggalAmbil;
    private LocalTime jamAmbil;
    private MetodePengambilan metodePengambilan;
    private String catatanPesanan;
    private double totalHarga;
    private StatusPesanan statusPesanan;

    private List<DetailPesanan> detailPesanan;
    private List<Pembayaran> detailPembayaran;

    public Pesanan(Admin admin, Pelanggan pelanggan) {
        this.admin = admin;
        this.pelanggan = pelanggan;
        this.tanggalPesan = LocalDateTime.now();
        this.statusPesanan = StatusPesanan.MENUNGGU_KONFIRMASI;
        this.detailPesanan = new ArrayList<>();
        this.detailPembayaran = new ArrayList<>();
    }

    public BigDecimal hitungTotalHarga() {
        BigDecimal total = BigDecimal.ZERO;

        for (DetailPesanan detail : detailPesanan) {
            total = total.add(
                BigDecimal.valueOf(detail.hitungSubtotal())
            );
        }

        this.totalHarga = total.doubleValue();
        return total;
    }

    public void perbaruiStatusPesanan() {
        if (detailPembayaran.isEmpty()) {
            statusPesanan = StatusPesanan.MENUNGGU_KONFIRMASI;
        }
    }

    public void tambahDetailPesanan(DetailPesanan detail) {
        detailPesanan.add(detail);
    }

    public void tambahPembayaran(Pembayaran pembayaran) {
        detailPembayaran.add(pembayaran);
    }
}