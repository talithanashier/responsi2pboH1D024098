public class PesawatTempur extends KendaraanGalaksi {

    private int rudal;

    public PesawatTempur(String nama, int kapasitas, int rudal) {
        super(nama, kapasitas);
        this.rudal = rudal;
    }

    @Override
    public void aktifkanMesin() {
        if (energi < 20) {
            System.out.println("Energi terlalu rendah! Pesawat tidak bisa diaktifkan.");
        } else {
            System.out.println("Mesin pesawat tempur diaktifkan.");
        }
    }

    @Override
    public void menjelajah(int km) {
        int konsumsi = km * 3;
        if (energi < konsumsi) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + km + " km.");
        } else {
            energi -= konsumsi;
            System.out.println("Pesawat tempur menjelajah sejauh " + km + " km.");
        }
    }

    public void tembakRudal(int jumlah) {
        if (rudal >= jumlah) {
            rudal -= jumlah;
            System.out.println("Menembakkan " + jumlah + " rudal!");
        } else {
            System.out.println("Rudal tidak mencukupi!");
        }
    }

    @Override
    public void isiEnergi(int jumlah) {
        energi = Math.min(100, energi + jumlah);
    }
}
