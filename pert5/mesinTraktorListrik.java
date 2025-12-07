public class mesinTraktorListrik extends mesinTraktor {
    private double kapasitasBaterai;

    public mesinTraktorListrik(String namaMesin, int tenagaHP, double kapasitasTarik, double kapasitasBaterai) {
        super(namaMesin, tenagaHP, kapasitasTarik);
        this.kapasitasBaterai = kapasitasBaterai;
    }

    @Override
    public void tampilInfo() {
        System.out.println("Mesin Traktor Listrik " + namaMesin +
                " | Tarik: " + kapasitasTarik + " ton | Baterai: " + kapasitasBaterai +
                " kWh | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    public double nilaiPerforma() {
        return tenagaHP + (kapasitasTarik * 10) + (kapasitasBaterai * 5) - 15;
    }

    @Override
    public String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }

    public String suaraMesin() {
        return "Bzzzzz! Mesin traktor listrik aktif!";
    }
}
