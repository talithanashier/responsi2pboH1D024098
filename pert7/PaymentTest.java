public class PaymentTest {
    public static void main(String[] args) {

        EWalletPayment pay = new EWalletPayment("OVO", 50000, 150000);

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.println("Saldo awal: " + 150000);

        System.out.println("Memproses pembayaran sebesar 50000...");
        System.out.println(pay.processPayment());

        System.out.println("Sisa saldo: " + pay.getBalance());
        System.out.println("Detail Transaksi: " + pay.getPaymentDetails());
    }
}
