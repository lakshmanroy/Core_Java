package classObject;

class Bike{
    int cc;
    double milage;

    void drive(){
        System.out.println("Driving "+ cc + " Message"+ milage);
    }
}

public class Example6 {
    public static void main(String[] args) {
        Bike b=new Bike();
        b.cc=450;
        b.milage=14.0;
        b.drive();
    }
}
