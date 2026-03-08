package edu.Proxy;

public class ProxyClass implements Calculate {

    private Calculate calculate = new OldClass();

    @Override
    public int calculateFactorial(int number, boolean useOldClass) {
        if (useOldClass) {
            return calculate.calculateFactorial(number, true);
        }


        int temp = 1;
        if(number < 0) {
            System.out.println("Введите число больше 0");
            return 0;
        } else if (number == 0 | number == 1) {
            return 1;
        }
        for (int i = 2; i <= number; i++) {

            temp *= i;
        }
        return temp;

    }
}
