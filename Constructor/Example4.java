//Zero argumnet constructor

package Constructor;

class Example{
    int x;
    double y;
    char z;

    Example(){
        x=100;
        y=400.0;
        z='A';
    }
}

public class Example4 {
    public static void main(String[] args) {
        Example ex=new Example();
        System.out.println(ex.x);
        System.out.println(ex.y);
        System.out.println(ex.z);
    }
}
