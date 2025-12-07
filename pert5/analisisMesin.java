import java.util.Arrays;
import java.util.Comparator;

public class analisisMesin {
    public static void main(String[] args) {

        defaultMesin[] daftar = new defaultMesin[5];

        daftar[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        daftar[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        daftar[2] = new mesinTraktorListrik("EcoTrac Z900", 303, 4.2, 70);
        daftar[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        daftar[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");
        for (defaultMesin m : daftar) {
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + m.nilaiPerforma());
            System.out.println();
        }

        System.out.println("=== SUARA MESIN ===");
        for (defaultMesin m : daftar) {
            if (m instanceof mesinMotor) {
                System.out.println(m.namaMesin + " → " + ((mesinMotor)m).suaraMesin());
            } else if (m instanceof mesinTraktorListrik) {
                System.out.println(m.namaMesin + " → " + ((mesinTraktorListrik)m).suaraMesin());
            } else if (m instanceof mesinTraktor) {
                System.out.println(m.namaMesin + " → " + ((mesinTraktor)m).suaraMesin());
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");
        defaultMesin terbaik = daftar[0];
        for (defaultMesin m : daftar) {
            if (m.nilaiPerforma() > terbaik.nilaiPerforma()) {
                terbaik = m;
            }
        }
        System.out.println(terbaik.namaMesin + " → " + terbaik.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");
        Arrays.sort(daftar, Comparator.comparingDouble(defaultMesin::nilaiPerforma).reversed());
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + daftar[i].namaMesin + " → " + daftar[i].nilaiPerforma());
        }
    }
}
