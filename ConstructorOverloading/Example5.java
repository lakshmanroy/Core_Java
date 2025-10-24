package ConstructorOverloading;

class Student{
    Student(){
        System.out.println("Personal details");
        System.out.println("Academic details");
    }
    Student(boolean exp){
        System.out.println("Personal details");
        System.out.println("Academic details");
        System.out.println("Experience details");
    }
}

public class Example5 {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student(true);
    }
}
