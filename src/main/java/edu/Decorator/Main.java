package edu.Decorator;

public class Main {
    static void main() {

        Trainable school = new School();
        Trainable university = new University();
        Trainable cookSchool = new CookDecorator(new School());

        school.teach();
        university.teach();
        cookSchool.teach();

    }
}
