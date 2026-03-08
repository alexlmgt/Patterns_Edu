package edu.Decorator;

public class University implements Trainable{
    @Override
    public void teach() {
        System.out.println("Я учу думать!");
    }
}
