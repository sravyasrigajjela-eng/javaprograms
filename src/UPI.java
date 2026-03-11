public class UPI extends payment{
    @Override
    void pay(double amount){
        System.out.println("processing upi payment for the amount:"+amount);
    }
}

