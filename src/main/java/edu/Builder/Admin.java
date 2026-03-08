package edu.Builder;

public class Admin {

    private int age;
    private String name;

    // ниже необязательные поля
    private String surname;
    private boolean isHere;
    private boolean hasTime;

    private Admin(AdminBuilder adminBuilder) {
       age = adminBuilder.age;
       name = adminBuilder.name;
       surname = adminBuilder.surname;
       isHere = adminBuilder.isHere;
       hasTime = adminBuilder.hasTime;
    }


    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public boolean isHere() {
        return isHere;
    }

    public boolean isHasTime() {
        return hasTime;
    }

    public static class AdminBuilder {
        private int age;
        private String name;
        private String surname;
        private boolean isHere;
        private boolean hasTime;

        public AdminBuilder(int age, String name){
            this.age = age;
            this.name = name;
        }

        public AdminBuilder setSurname(String surname) {
            this.surname = surname;
            return this;
        }

        public AdminBuilder setHere(boolean here) {
            this.isHere = here;
            return this;
        }

        public AdminBuilder setHasTime(boolean hasTime) {
            this.hasTime = hasTime;
            return this;
        }
        public Admin build() {
            return new Admin(this);
        }
    }

}
