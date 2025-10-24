//Non Static member

package Module2.StaticMember;

class Delta{
    int x=143;
    void test(){

    }
}
public class Example2 {
    public static void main(String[] args) {
        System.out.println(new Delta().x);
        new Delta().test();
    }
}
