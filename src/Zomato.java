public class Zomato {
    void order(String item,int quantity) {
        int total = quantity + 100;
        System.out.println("your order is :" + item);
        System.out.println("total bill is :" + total);
    }
    void order(String item,int quantity,String offercoupon) {
        int total=quantity+100;
        if(offercoupon.equals("ZOMATO2024")){
            total=total-50;
        }
        System.out.println("Your order is:"+item);
        System.out.println("total bill is:"+total);
        System.out.println("your offer code is applied :"+offercoupon);
    }
    public static void main(String[] args){
        Zomato obj = new Zomato();
        obj.order("pizza", 6);
        obj.order("applejuice", 2,"sravya");
    }
}

