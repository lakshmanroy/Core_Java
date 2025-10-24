class Apple{
    static char p='A';
    static boolean q=true;

    static void help(){
        System.out.println("Help method()..");
    }
    static void play(){
        System.out.println("Play method()..");
    }
}
public class Example1 {
    public static void main(String[] args) {
        System.out.println(Apple.p);
        System.out.println(Apple.q);
        Apple.help();
        Apple.play();
    }
}
