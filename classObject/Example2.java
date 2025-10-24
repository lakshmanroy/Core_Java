//class

package classObject;

class Students{
    String name;
    double cgpa;

    void study(){
        System.out.println(name + " Studying");
    }
    void week(){
        System.out.println(name + " writing"+cgpa);
    }
    
}

public class Example2 {
    public static void main(String[] args) {
        Students s=new Students();
        s.name="Lakshman";
        s.cgpa=8.3;
        System.out.println(s.name);
        System.out.println(s.cgpa);
        s.study();
        s.week();
    }
}
