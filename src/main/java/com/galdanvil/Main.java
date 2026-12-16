package com.galdanvil;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Задание 1: Студенты ---");
        Set<Student> students = new HashSet<>();
        students.add(new Student("Иван", "A-1", 1, 4.5));
        students.add(new Student("Петр", "A-1", 1, 2.5));
        students.add(new Student("Мария", "A-2", 2, 4.8));
        students.add(new Student("Олег", "A-2", 2, 2.9));
        students.add(new Student("Анна", "A-3", 3, 3.5));

        System.out.println("Список до обработки: " + students);
        processStudents(students);
        System.out.println("Список после обработки: " + students);

        printStudents(students, 2);
               System.out.println("\n--- Задание 2: Телефонный справочник ---");
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иванов", "+79991112233");
        phoneBook.add("Иванов", "+79994445566");
        phoneBook.add("Петров", "+79998887766");

        System.out.println("Телефоны Иванова: " + phoneBook.get("Иванов"));
        System.out.println("Телефоны Петрова: " + phoneBook.get("Петров"));
        System.out.println("Телефоны Сидорова: " + phoneBook.get("Сидоров"));
    }

        public static void processStudents(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getAverageGrade() < 3.0) {
                iterator.remove();
                s.setCourse(s.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");
        for (Student s : students) {
            if (s.getCourse() == course) {
                System.out.println(s.getName());
            }
        }
        