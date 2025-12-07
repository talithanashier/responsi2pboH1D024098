public class UjiBarang {
    public static void main(String[] args) {

        System.out.println("=== INVENTARIS TOKO NADAKITA ===");

        BarangMusik gitar = new BarangMusik("GTR-001", "Gitar Akustik Yamaha");
        gitar.setHarga(1500000.0);
        gitar.tambahStok(5);

        BarangMusik drum = new BarangMusik("DRM-001", "Drum Set Pearl", 8500000.0, 3);

        gitar.tampilInfo();
        drum.tampilInfo();
    }
}
