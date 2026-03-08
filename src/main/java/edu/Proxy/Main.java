package edu.Proxy;

public class Main {
    static void main() throws InterruptedException {

        User user = new User();
        long startTime = System.currentTimeMillis();
        user.printCalculate(11, true);
        long endTime = System.currentTimeMillis();
        System.out.println("Время выполнения " + (endTime - startTime));

        System.out.println("------------------------------------");

        long startTime2 = System.currentTimeMillis();
        user.printCalculate(11, false);
        long endTime2 = System.currentTimeMillis();
        System.out.println("Время выполнения " + (endTime2 - startTime2));


    }


}
