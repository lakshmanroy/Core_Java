//parameterized constructor

package Constructor;

class Container{
    int capacity;

    Container(int args){
        capacity=args;
    }
}

public class Example5 {
    public static void main(String[] args) {
       Container c1=new Container(500);
       System.out.println(c1.capacity);

       Container c2=new Container(1000);
       System.out.println(c2.capacity);
    }
}
