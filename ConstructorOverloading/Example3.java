package ConstructorOverloading;

class Software{
    Software(int a,String s){
        System.out.println("Developer");
    }
    Software(String s,int a){
        System.out.println("test");
    }
}

public class Example3 {
    public static void main(String[] args) {
        Software s1=new Software(10, "s");
        Software s2=new Software("raju",10 );
    }
}
