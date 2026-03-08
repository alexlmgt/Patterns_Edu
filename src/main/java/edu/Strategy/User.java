package edu.Strategy;

public class User {
    LearnStrategy learnStrategy;
    public void learn() {
        learnStrategy.learn();
    }

    private String name;
    private int age;

    public User(    int age, String name) {
        this.name = name;
        this.age = age;
    }


    public void setLearnStrategy(LearnStrategy learnStrategy) {
        this.learnStrategy = learnStrategy;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
