package ru.butakov.people;

public class Person {
    private final Name name;
    private int height;
    private final Person father;

    public Person(Name name, int height, Person father) {
        if (name == null) {
            throw new IllegalArgumentException("Имя не задано");
        }

        checkHeight(height);
        this.name = name;
        this.height = height;
        this.father = father;
    }

    public Person(Name name, int height) {
        this(name, height, null);
    }

    private void checkHeight(int value) {
        if (value <= 0 || value > 500) {
            throw new IllegalArgumentException("Рост должен быть от 1 до 500");
        }
    }

    public Name getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        checkHeight(height);
        this.height = height;
    }

    public Person getFather() {
        return father;
    }

    @Override
    public String toString() {
        return name + ", рост: " + height;
    }
}
