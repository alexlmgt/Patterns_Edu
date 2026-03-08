package edu.Strategy;

public class Schoolboy extends User {
    public Schoolboy(int age, String name) {
        super(age, name);
        this.learnStrategy = new EasyLearnStrategy();
    }
}
