package edu.ChainOfResponsibility;
import edu.Strategy.User;

public class Main {
    static void main() {

        User user = new User(15, "Djon");
        User user2 = new User(3, "Miho");
        User user3 = new User(56, "Ivan");

        Handler babyHandler = new BabyHandler();
        Handler schoolboyHandler = new SchoolboyHandler();
        Handler studentHandler = new StudentHandler();

        babyHandler.setNext(schoolboyHandler);
        schoolboyHandler.setNext(studentHandler);


        babyHandler.handleRequest(user.getAge());
        babyHandler.handleRequest(user2.getAge());
        babyHandler.handleRequest(user3.getAge());

    }
}
