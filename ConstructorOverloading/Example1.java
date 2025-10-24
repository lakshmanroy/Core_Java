//Constructor overloading city

package ConstructorOverloading;

class City{
    City(int a){
        System.out.println("New york");
    }
    City(double b){
        System.out.println("London");
    }
    City(String s){
        System.out.println("Paris");
    }
}

public class Example1 {
    public static void main(String[] args) {
        City c1=new City(10);
        City c2=new City(10.0);
        City c3=new City("Bihar");
    }
}
