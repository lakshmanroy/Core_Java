//parameterized construtor

package Constructor;

class Employee{
    int id;
    double ctc;

    Employee(int i,double d){
        id=i;
        ctc=d;
    }
}

public class Example6 {
    public static void main(String[] args) {
        Employee e1=new Employee(101,100.00);
        System.out.println(e1.id);
        System.out.println(e1.ctc);
    }
}
