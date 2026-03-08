package edu.Proxy;

public class OldClass implements Calculate {
    private final String message = "очень важное сообщение";

    public String getMessage() {
        return message;
    }

    public int calculateFactorial(int number, boolean useOldClass) {
        int temp = 1;
        if(number < 0) {
            System.out.println("Введите число больше 0");
            return 0;
        } else if (number == 0 | number == 1) {
            return 1;
        }
        for (int i = 2; i <= number; i++) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            temp *= i;
        }
        return temp;
    }
}
