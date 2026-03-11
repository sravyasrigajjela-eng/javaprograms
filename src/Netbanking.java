public class Netbanking extends payment{
    @Override
    void pay(double amount){
        System.out.println("Processing netBanking payment of amount:"+amount);
    }
}