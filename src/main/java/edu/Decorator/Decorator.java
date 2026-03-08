package edu.Decorator;

public abstract class Decorator implements Trainable{
    protected Trainable trainable;

    public Decorator(Trainable trainable) {
        this.trainable = trainable;
    }

    @Override
    public void teach() {
        trainable.teach();
    }
}
