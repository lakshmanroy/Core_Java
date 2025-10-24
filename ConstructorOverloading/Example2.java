// pass the argument multiple

package ConstructorOverloading;

class Briyani{
    Briyani(int a){
        System.out.println("Vegetable Briyani");
    }
    Briyani(int a,int b){
        System.out.println("Chicken Briyani");
    }
    Briyani(int a,int b,int c){
        System.out.println("Mutton Chicken");
    }
}

public class Example2 {
    public static void main(String[] args) {
        Briyani b1=new Briyani(10);
        Briyani b2=new Briyani(10,20);
        Briyani b3=new Briyani(10,20,30);
    }
}
