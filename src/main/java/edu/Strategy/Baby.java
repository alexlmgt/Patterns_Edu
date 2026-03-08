package edu.Strategy;

public class Baby extends User {
    public Baby(int age, String name) {
        super(age, name);
        this.learnStrategy = new NoLearnStrategy();
    }
}
