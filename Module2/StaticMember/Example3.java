package Module2.StaticMember;

class Example{
    int a=20;
    char ch='L';

    void disp(){
        System.out.println("Excuting disp()..");
    }
    void help(){
        System.out.println("Excuting help()..");
    }
}
public class Example3 {
    public static void main(String[] args) {
        // System.out.println(new Example().a);
        // System.out.println(new Example().ch);

        // new Example().disp();
        // new Example().help();

        Example ex=new Example();
        System.out.println(ex.a);
        System.out.println(ex.ch);
        ex.disp();
        ex.help();
    }
} 
