package edu.Strategy;

public class Student extends User{
    public Student(int age, String name) {
        super(age, name);
        this.learnStrategy = new HardLearnStrategy();
    }
}
