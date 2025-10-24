//parameterized constructor and argument and data member are having the same name we can use this keyword

package Constructor;

class Product{
    int pid;
    double price;
    double rating;

    Product(int pid,double price,double rating){
        this.pid=pid;
        this.price=price;
        this.rating=rating;
    }
}

public class Example7 {
    public static void main(String[] args) {
        Product p1=new Product(1, 1000, 4.5);
        System.out.println(p1.pid);
        System.out.println(p1.price);
        System.out.println(p1.rating);
    }
}
