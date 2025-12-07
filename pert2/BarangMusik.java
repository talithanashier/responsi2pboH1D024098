public class BarangMusik {

    private String kode;
    private String nama;
    private double harga;
    private int stok;

    // Cara 1: hanya kode dan nama
    public BarangMusik(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
        this.harga = 0.0;
        this.stok = 0;
    }

    // Cara 2: kode, nama, harga
    public BarangMusik(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = 0;
    }

    // Cara 3: lengkap
    public BarangMusik(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void tambahStok(int jumlah) {
        this.stok += jumlah;
    }

    public void tampilInfo() {
        System.out.println("Alat musik " + nama + " | Kode: " + kode +
                " | Harga: Rp " + harga + " | Stok: " + stok + " unit");
    }
}
