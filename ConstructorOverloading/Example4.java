package ConstructorOverloading;

class Amazone{
    Amazone(){
        System.out.println("Shopping");
    }
    Amazone(double shopkeper){
        System.out.println("shipping");
        System.out.println("music");
        System.out.println("Prime vidwo");
    }
}

public class Example4 {
    public static void main(String[] args) {
        Amazone a1=new Amazone();
        Amazone a2=new Amazone(10.0);
    }
}
