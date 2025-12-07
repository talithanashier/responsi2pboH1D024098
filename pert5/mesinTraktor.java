public class mesinTraktor extends defaultMesin {
    protected double kapasitasTarik;

    public mesinTraktor(String namaMesin, int tenagaHP, double kapasitasTarik) {
        super(namaMesin, tenagaHP);
        this.kapasitasTarik = kapasitasTarik;
    }

    @Override
    public void tampilInfo() {
        System.out.println("Mesin Traktor " + namaMesin + " | Tarik: " + kapasitasTarik + " ton | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    public double nilaiPerforma() {
        return tenagaHP - (kapasitasTarik * 0.4);
    }

    @Override
    public String kategoriMesin() {
        return "Mesin Traktor";
    }

    public String suaraMesin() {
        return "GGGRRRR! Hidup Mesinnn!";
    }
}
