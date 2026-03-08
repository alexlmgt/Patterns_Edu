package edu.Strategy;

public class Main {
    static void main() {

        User baby = new Baby(3, "Alex");
        baby.learn();
        baby.setLearnStrategy(new EasyLearnStrategy());
        baby.learn();


    }
}
