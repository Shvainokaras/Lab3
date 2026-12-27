package ru.butakov.animals;

public class Animals {

    public interface Meowable {
        void meow();
    }

    public static class Cat implements Meowable {
        private final String name;

        public Cat(String name) {
            this.name = name;
        }

        @Override
        public void meow() {
            System.out.println(name + ": мяу!");
        }

        @Override
        public String toString() {
            return "кот: " + name;
        }
    }

    public static class Toy implements Meowable {
        private final String name;

        public Toy(String name) {
            this.name = name;
        }

        @Override
        public void meow() {
            System.out.println(name + ": мяу-мяу!");
        }

        @Override
        public String toString() {
            return "игрушка: " + name;
        }
    }
}
