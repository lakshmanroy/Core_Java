package ConstructorOverloading;

class Nexon{
    Nexon(int a){
        System.out.println("Nexon - petrol");
    }
    Nexon(double d){
        System.out.println("Nexon-diesel");
    }
    Nexon(String s){
        System.out.println("Nexon-electric");
    }
}

public class Example6 {
    public static void main(String[] args) {
        Nexon n1=new Nexon(10);
        Nexon n2=new Nexon(10.0);
        Nexon n3=new Nexon("Nexon");
    }
}
