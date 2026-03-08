package edu.Builder;

public class Main {
    static void main() {

        Admin admin = new Admin.AdminBuilder(22, "Mike").build();
        System.out.println(admin.getSurname());

        Admin admin2 = new Admin.AdminBuilder(56, "Max").setSurname("Ivanov").setHere(true).build();
        System.out.println(admin2.getName() + " " + admin2.getSurname() + " " + admin2.isHere());


    }
}
