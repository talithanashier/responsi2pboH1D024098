public class UjiGalaksi {
    public static void main(String[] args) {

        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===");

        System.out.println("\n--- PESAWAT TEMPUR ---");
        PesawatTempur p = new PesawatTempur("Astra-Fury", 2, 8);

        p.aktifkanMesin();
        p.menjelajah(10);
        p.menjelajah(30);
        p.tembakRudal(3);
        p.tampilStatus();

        System.out.println("\n--- KAPAL EKSPLORASI ---");
        KapalEksplorasi k = new KapalEksplorasi("Voyager X", 10, 4);

        k.aktifkanMesin();
        k.menjelajah(15);
        k.scanPlanet("Kepler-442b");
        k.tampilStatus();
    }
}
