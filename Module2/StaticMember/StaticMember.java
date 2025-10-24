// static member

package Module2.StaticMember;
class Demo{
    static int x=500;
    static void test(){
        System.out.println("Excuting test()..");
    }
}
public class StaticMember {
    public static void main(String[] args) {
        System.out.println(Demo.x);
    }
}