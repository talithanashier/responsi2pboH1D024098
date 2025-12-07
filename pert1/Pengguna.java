public class Pengguna {
    // Data pribadi
    int umur;           // tahun
    double berat;       // kg
    double tinggi;      // cm

    // Konstanta faktor aktivitas (tidak bisa diubah)
    final double faktorAktivitas = 1.2;

    // Constructor
    public Pengguna(int umur, double berat, double tinggi) {
        this.umur = umur;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    // 1. Menghitung BMI (fungsi)
    public double hitungBMI() {
        double tinggiMeter = tinggi / 100.0;
        return berat / (tinggiMeter * tinggiMeter);
    }

    // 2. Menampilkan kategori BMI (prosedur)
    public void tampilKategori() {
        double bmi = hitungBMI();
        if (bmi < 18.5) {
            System.out.println("Kategori: Kurus");
        } else if (bmi < 25) {
            System.out.println("Kategori: Normal");
        } else {
            System.out.println("Kategori: Obesitas");
        }
    }

    // 3. Menghitung kebutuhan kalori (fungsi)
    public double hitungKalori() {
        return berat * faktorAktivitas * 10;
    }

    // 4. Menampilkan semua informasi (prosedur)
    public void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Berat: " + berat + " kg");
        System.out.println("Tinggi: " + tinggi + " cm");

        double bmi = hitungBMI();
        // format BMI dua angka di belakang koma
        System.out.printf("BMI: %.2f%n", bmi);

        // tampilkan kategori menggunakan method
        tampilKategori();

        // kebutuhan kalori, bulatkan sesuai contoh (atau tampilkan desimal)
        System.out.println("Kebutuhan Kalori: " + (int) hitungKalori() + " kal/hari");
        System.out.println("====================================");
    }
}
