//Mobile

package classObject;

class Mobile{
    String model;
    double price;

    void call(){
        System.out.println("Calling "+model);
    }
    void message(){
        System.out.println(model +" messagePrice " + price);
    }
}

public class Example5 {
    public static void main(String args[]){
        Mobile m=new Mobile();
        m.model="Oppo";
        m.price=200000.0;
        m.call();
        m.message();
    }
}
