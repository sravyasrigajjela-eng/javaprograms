// program to create and build a program with class object ,my exmple is about  school
public class school {
    String name;
    int floor;
    String address;
    void showDetails(String address){
        System.out.println("address of school:"+address);
    }
    public static void main(String[] args){
        school obj=new school();
        obj.name="SRAVYAGAJJELA";
        obj.floor=4;
        obj.address="SRI CHAITANYA E-TECHNO HIGH SCHOOL";
        System.out.println("name of the student:"+obj.name);
        System.out.println("address of the school:"+obj.address);
        System.out.println("floor in the school is:"+obj.floor);
    }
}
