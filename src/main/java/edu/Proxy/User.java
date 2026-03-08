package edu.Proxy;

public class User {
    private Calculate calculate = new ProxyClass();

    public void printCalculate(int number, boolean useOldClass) {
        System.out.println(calculate.calculateFactorial(number, useOldClass));
    }
}
