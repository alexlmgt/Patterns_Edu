package edu.Strategy;

public class NoLearnStrategy implements LearnStrategy{
    @Override
    public void learn() {
        System.out.println("Обучение не нужно!");
    }
}
