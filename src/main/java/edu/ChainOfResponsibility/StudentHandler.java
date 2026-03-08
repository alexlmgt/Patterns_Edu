package edu.ChainOfResponsibility;

public class StudentHandler extends Handler{
    @Override
    public void handleRequest(int age) {
        if (age >= 18) {
            System.out.println("Настало время приключений! (нет)");
        } else if (next != null) {              // таких ситуаций в данном примере нет
            next.handleRequest(age);
        }
    }
}
