public class KapalEksplorasi extends KendaraanGalaksi {

    private int modulScan;

    public KapalEksplorasi(String nama, int kapasitas, int modulScan) {
        super(nama, kapasitas);
        this.modulScan = modulScan;
    }

    @Override
    public void aktifkanMesin() {
        if (energi < 15) {
            System.out.println("Energi terlalu rendah! Kapal tidak dapat berangkat.");
        } else {
            System.out.println("Kapal eksplorasi siap berangkat!");
        }
    }

    @Override
    public void menjelajah(int km) {
        int konsumsi = km * 2;
        if (energi < konsumsi) {
            System.out.println("Energi tidak mencukupi!");
        } else {
            energi -= konsumsi;
            System.out.println("Kapal eksplorasi menjelajah sejauh " + km + " km.");
        }
    }

    public void scanPlanet(String planet) {
        System.out.println("Melakukan scan pada planet " + planet +
                " dengan modul level " + modulScan + ".");
    }

    @Override
    public void isiEnergi(int jumlah) {
        energi = Math.min(100, energi + jumlah);
    }
}
