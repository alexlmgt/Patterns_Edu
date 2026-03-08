package edu.ChainOfResponsibility;

public class SchoolboyHandler extends Handler{
    @Override
    public void handleRequest(int age) {
        if (age < 18) {
            System.out.println("Время учить уроки!");
        } else if (next != null) {
            next.handleRequest(age);
        }
    }
}
