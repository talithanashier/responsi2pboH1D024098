public abstract class KendaraanGalaksi {
    protected String nama;
    protected int energi;
    protected int kapasitas;

    public KendaraanGalaksi(String nama, int kapasitas) {
        this.nama = nama;
        this.energi = 100;
        this.kapasitas = kapasitas;
    }

    public void tampilStatus() {
        System.out.println(nama + " | Energi: " + energi + "% | Kapasitas: "
                + kapasitas + " orang");
    }

    public abstract void aktifkanMesin();
    public abstract void menjelajah(int km);
    public abstract void isiEnergi(int jumlah);
}
