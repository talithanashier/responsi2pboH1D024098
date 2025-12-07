public class Member extends Customer {

    private int poin;
    private String level;

    public Member(String nama, String id, int totalBelanja, int poin, String level) {
        super(nama, id, totalBelanja);
        this.poin = poin;
        this.level = level;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Poin Reward: " + poin + " | Level: " + level);
    }
}
