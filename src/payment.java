abstract public class payment{
    abstract void pay(double amount);
    public void generateReceipt(double amount){
        System.out.println("Receipt generated for amount:"+amount);
    }
    public void paymentStarted(){
        System.out.println("payment process has begin.");
    }
    public void paymentProcessing(){
        System.out.println("processing payment");
    }
    public void paymentCompleted(){
        System.out.println("payment done successfully");
    }
}
