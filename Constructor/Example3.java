//Zero Argument Constructor

package Constructor;

class Delta{
    int num;
    void play(){
        System.out.println("Excuting play()..");
    }
     Delta(){
        System.out.println("Excuting Delta()...");
        num=10;
    }
}

public class Example3 {
    public static void main(String[] args) {
        Delta ref=new Delta();
        System.out.println(ref.num);
        ref.play();
    }
}
