package ru.butakov.birds;

import java.util.Random;

public class Birds {

    public abstract static class Bird {
        private final String name;

        public Bird(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public abstract void sing();

        @Override
        public String toString() {
            return name;
        }
    }

    public static class Sparrow extends Bird {
        public Sparrow(String name) {
            super(name);
        }

        @Override
        public void sing() {
            System.out.println("чырык");
        }
    }

    public static class Cuckoo extends Bird {
        private final Random random = new Random();

        public Cuckoo(String name) {
            super(name);
        }

        @Override
        public void sing() {
            int count = random.nextInt(10) + 1;

            for (int i = 0; i < count; i++) {
                System.out.println("ку-ку");
            }
        }
    }

    public static class Parrot extends Bird {
        private final String text;
        private final Random random = new Random();

        public Parrot(String name, String text) {
            super(name);

            if (text == null || text.isEmpty()) {
                throw new IllegalArgumentException("Текст не должен быть пустым.");
            }

            this.text = text;
        }

        @Override
        public void sing() {
            int length = random.nextInt(text.length()) + 1;
            System.out.println(text.substring(0, length));
        }
    }
}
