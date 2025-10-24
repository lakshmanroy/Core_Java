//Employee
package classObject;

class Employee{
    int id;
    String name;
    double sal;

    void work(){
        System.out.println(id + " " + name);
    }
}

public class Example3 {
    public static void main(String[] args) {
        Employee ex=new Employee();
        ex.id=101;
        ex.name="Lakshman";
        ex.work();

        Employee ex1=new Employee();
        ex1.id=102;
        ex1.name="Riya";
        ex1.work();
    }
}
