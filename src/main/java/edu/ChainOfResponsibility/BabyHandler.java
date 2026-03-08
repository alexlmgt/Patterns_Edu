package edu.ChainOfResponsibility;

public class BabyHandler extends Handler {
    @Override
    public void handleRequest(int age) {
        if (age < 7) {
            System.out.println("Детишкам пора спать!");
        } else if (next != null) {
            next.handleRequest(age);
        }
    }
}
