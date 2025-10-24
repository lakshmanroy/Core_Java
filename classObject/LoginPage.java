package classObject;

class LoginPages{
    String username;
    String password;

    void Login(){
        System.out.println("Login Success " +username + " password is " +password);
    }
    void forgotPassword(){
        System.out.println("Forgot Password for " +username+ " new password is " + password);
    }
}

public class LoginPage {
    public static void main(String[] args) {
        LoginPages p=new LoginPages();
        p.username="Ravi";
        p.password="Ravi@gmail.com";
        p.Login();

        LoginPages p1=new LoginPages();
        p1.username="Lakshman";
        p1.password="Lakshman@123";
        p1.forgotPassword();
    }
}
