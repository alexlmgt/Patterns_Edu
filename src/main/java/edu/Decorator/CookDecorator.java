package edu.Decorator;

public class CookDecorator extends Decorator{
    public CookDecorator(Trainable trainable) {
        super(trainable);
    }

    @Override
    public void teach(){
        teachCook(trainable);
        trainable.teach();
    }

    private void teachCook(Trainable trainable) {
        System.out.print("Я учу готовить! А так же ");
    }
}
