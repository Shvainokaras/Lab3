package ru.butakov.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;
import ru.butakov.animals.Animals.Cat;
import ru.butakov.animals.Animals.Meowable;
import ru.butakov.animals.Animals.Toy;
import ru.butakov.birds.Birds.Bird;
import ru.butakov.birds.Birds.Cuckoo;
import ru.butakov.birds.Birds.Parrot;
import ru.butakov.birds.Birds.Sparrow;
import ru.butakov.geometry.Point;
import ru.butakov.geometry.Point3D;
import ru.butakov.people.Name;
import ru.butakov.people.Person;
import ru.butakov.secret.Secret;

public class Main {

    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №3 - ВАРИАНТ 3");

        System.out.println("\n1.7 Непустые имена");
        Name name = new Name("Иван", "Иванович", "Иванов");
        System.out.println(name);
        try {
            new Name(null, null, null);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        System.out.println("\n1.8 Человек меняется");
        Person father = new Person(new Name("Пётр", null, "Сидоров"), 180);
        Person son = new Person(new Name("Иван", null, "Сидоров"), 175, father);
        System.out.println(son);
        son.setHeight(178);
        System.out.println("Новый рост: " + son.getHeight());
        System.out.println("Отец: " + son.getFather());

        System.out.println("\n2.2 Секреты");
        Secret first = new Secret("Алексей", "На самом деле я Игорь");
        Secret second = new Secret(first, "Борис");
        Secret third = new Secret(second, "Виктор");
        System.out.println(third);
        System.out.println("Номер: " + third.getNumber());
        System.out.println("После Бориса: " + second.getPeopleAfter());
        System.out.println("Следующий хранитель: " + second.getKeeper(1));
        System.out.println("Разница длины: " + second.getLengthDifference(1));

        try {
            new Secret(first, "Григорий");
        } catch (IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }

        System.out.println("\n3.5 Трехмерная точка");
        Point3D point3D = new Point3D(4, 2, 5);
        System.out.println(point3D);

        System.out.println("\n4.3 Птицы");
        Bird[] birds = {
                new Sparrow("Воробей"),
                new Cuckoo("Кукушка"),
                new Parrot("Попугай", "А я попуг")
        };

        for (Bird bird : birds) {
            System.out.print(bird + ": ");
            bird.sing();
        }

        System.out.println("\n5.4 Мяуканье");
        Meowable[] objects = {
                new Cat("Барсик"),
                new Cat("Мурзик"),
                new Toy("Игрушечный кот")
        };
        makeMeow(objects);

        System.out.println("\n6.2 Сравнение точек");
        Point firstPoint = new Point(5, 7);
        Point secondPoint = new Point(5, 7);
        Point thirdPoint = new Point(2, 3);

        System.out.println(firstPoint.equals(secondPoint));
        System.out.println(firstPoint.equals(thirdPoint));

        System.out.println("\n7.3 Возведение в степень");
        if (args.length >= 2) {
            System.out.println(power(args[0], args[1]));
        } else {
            System.out.println("Аргументы не заданы");
        }
        
        System.out.println("\n8.4 Клонирование точки");
        Point3D original = new Point3D(1, 2, 3);
        Point3D copy = original.clone();
        System.out.println("Исходная точка: " + original);
        System.out.println("Копия: " + copy);
        copy.setZ(10);
        System.out.println("После изменения копии:");
        System.out.println("Исходная точка: " + original);
    }

    
    public static void makeMeow(Meowable[] objects) {
        for (Meowable object : objects) {
            object.meow();
        }
    }

    public static double power(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }
}
