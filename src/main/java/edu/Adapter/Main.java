package edu.Adapter;

public class Main {
    static void main() {

        UseBrain human = new SmartHuman(new Human());
        human.think();

    }
}
