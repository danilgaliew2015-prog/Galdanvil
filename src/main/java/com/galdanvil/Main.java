package com.galdanvil;

public class Main {
    public static void main(String[] args) {
        // --- Задание 1 ---
        Bowl bowl = new Bowl(10);
        Cat cat1 = new Cat("Барсик");
        Cat cat2 = new Cat("Мурзик");
        Dog dog1 = new Dog("Бобик");

        Cat[] cats = {cat1, cat2};
        cat1.eat(bowl, 6);
        cat2.eat(bowl, 5); // Не хватит еды

        for (Cat cat : cats) {
            System.out.println("Кот " + cat.name + " сыт: " + cat.isFull());
        }

        bowl.addFood(20);
        cat2.eat(bowl, 5);
        System.out.println("Кот " + cat2.name + " сыт: " + cat2.isFull());

        dog1.run(150);
        dog1.swim(5);
        cat1.swim(10);

        System.out.println("Всего животных: " + Animal.countAnimals);
        System.out.println("Всего котов: " + Cat.countCats);
        System.out.println("Всего собак: " + Dog.countDogs);

        // --- Задание 2 ---
        System.out.println("\n--- Геометрия ---");
        Shape circle = new Circle(5.0, "Красный", "Черный");
        Shape rectangle = new Rectangle(4.0, 6.0, "Синий", "Белый");
        Shape triangle = new Triangle(3.0, 4.0, 5.0, "Зеленый", "Желтый");

        circle.printInfo();
        rectangle.printInfo();
        triangle.printInfo();
    }
}