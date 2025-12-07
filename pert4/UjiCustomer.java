public class UjiCustomer {
    public static void main(String[] args) {

        System.out.println("=== DATA CUSTOMER BELANJAKU ===");

        System.out.println("Status: Customer Biasa");
        Customer c1 = new Customer("Budi Santoso", "CST-001", 500000);
        c1.tampilInfo();

        System.out.println("\nStatus: Member");
        Member m1 = new Member("Siti Aminah", "MBR-110", 1250000, 240, "Gold");
        m1.tampilInfo();
    }
}
