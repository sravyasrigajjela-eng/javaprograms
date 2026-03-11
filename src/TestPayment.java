public class TestPayment {
    public static void main(String[] args) {
        cardPayment CardPayment = new cardPayment();
        CardPayment.pay(5000);
        CardPayment.paymentStarted();
        CardPayment.paymentCompleted();
        CardPayment.generateReceipt(5000);
        Netbanking netBanking = new Netbanking();
        netBanking.pay(5000);
        netBanking.paymentStarted();
        netBanking.paymentCompleted();
        netBanking.generateReceipt(5000);
        UPI upi = new UPI();
        upi.pay(5000);
        upi.paymentStarted();
        upi.paymentCompleted();
        upi.generateReceipt(5000);
    }
}
