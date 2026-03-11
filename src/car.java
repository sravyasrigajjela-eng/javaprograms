//program to print class and object and also to create class and object
public class car {

    String color="red";
    int speed=200;
    void showDetails(String color){
        System.out.println("car color is:"+color);
    }
    public static void main(String[] args){
        car obj=new car();
        obj.color="RED";
        obj.speed=100;
        obj.showDetails(obj.color);
        System.out.println("car speed is:"+obj.speed);
    }
}



