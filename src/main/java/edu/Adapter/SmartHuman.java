package edu.Adapter;

public class SmartHuman implements UseBrain{
    private Human human;

    public SmartHuman(Human human) {
        this.human = human;
    }

    @Override
    public void think() {
        this.human.read();
        this.human.listen();
    }
}
