// default constructor

package Constructor;

class Demo{
    int x=100;
    void test(){
        System.out.println("Excuting test()..");
    }
}

public class Example2 {
    public static void main(String[] args) {
        Demo d=new Demo();
        System.out.println(d.x);
        d.test();
    }
}
