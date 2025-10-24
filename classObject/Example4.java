package classObject;

class Player{
    String name;
    int jersyNumber;

    void play(){
        System.out.println(name + " is playing jersyNumber " + jersyNumber);
    }
}

public class Example4 {
    public static void main(String[] args) {
        Player p=new Player();
        p.name="Virat Kohli";
        p.jersyNumber=18;
        p.play();

        Player p1=new Player();
        p1.name="Rohit Sharma";
        p1.jersyNumber=48;

        p1.play();
    }
}
