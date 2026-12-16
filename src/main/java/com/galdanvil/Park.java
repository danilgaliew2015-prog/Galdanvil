package com.galdanvil;

public class Park {

    public static class Attraction {
        String name;
        String workingHours;
        double price;

        public Attraction(String name, String workingHours, double price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("Аттракцион: " + name +
                    " | Время работы: " + workingHours +
                    " | Цена: " + price + " руб.");
        }
    }
}