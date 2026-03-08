package edu.Decorator;

public class School implements Trainable{
    @Override
    public void teach() {
        System.out.println("Я учу считать!");
    }
}
