package Module2.StaticMember;

class Example1{
    String s="Hello";
    int id=100;
    void play(){
        System.out.println("Excuting play()..");
    }
    void supply(){
        System.out.println("Excuting supply()..");
    }
}

public class Example4 {
    public static void main(String[] args) {
        Example1 ex=new Example1();
        System.out.println(ex.s);
        System.out.println(ex.id);
        ex.play();
        ex.supply();

    }
}
