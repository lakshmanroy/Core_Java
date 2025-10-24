//class
package classObject;

class Student{
    double cgpa=8.4;
    String name="Lakshman";

     void study(){
        System.out.println("Excuting study()..");
    }
     void write(){
        System.out.println("Excuting write()..");
    }
}

public class Example1 {
    public static void main(String args[]){
        Student sc=new Student();
        System.out.println(sc.cgpa);
        System.out.println(sc.name);
        sc.study();
        sc.write();
    }
}

