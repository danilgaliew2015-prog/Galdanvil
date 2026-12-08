package com.galdanvil;

public class Main {

    // Метод проверки и суммирования
    public static void processArray(String[][] arr) throws MyArraySizeException, MyArrayDataException {
        // 1. Проверка размера массива (должен быть строго 4x4)
        if (arr.length != 4) {
            throw new MyArraySizeException("Неверный размер массива. Ожидалось 4 строки, а получено: " + arr.length);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length != 4) {
                throw new MyArraySizeException("Неверный размер массива. В строке " + i + " ожидалось 4 столбца, а получено: " + arr[i].length);
            }
        }

        // 2. Суммирование
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                String cell = arr[i][j];
                try {
                    sum += Integer.parseInt(cell);
                } catch (NumberFormatException e) {
                    // Если не получилось - кидаем наше исключение с координатами
                    throw new MyArrayDataException("Неверные данные в ячейке [" + i + "][" + j + "]. Значение: '" + cell + "'");
                }
            }
        }

        System.out.println("Сумма всех элементов массива: " + sum);
    }

    public static void main(String[] args) {
        // --- Задание 3: Вызов метода и обработка исключений ---
        System.out.println("--- Проверка массива 4x4 ---");

        // Тестовый массив: 3 нормальных числа и одна ошибка
        String[][] goodArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"} // Поменяй на "abc", чтобы проверить MyArrayDataException
        };

        try {
            processArray(goodArray);
        } catch (MyArraySizeException e) {
            System.out.println("ОШИБКА РАЗМЕРА: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("ОШИБКА ДАННЫХ: " + e.getMessage());
        }

        // --- Задание 4: Генерация и ловля ArrayIndexOutOfBoundsException ---
        System.out.println("\n--- Проверка ArrayIndexOutOfBoundsException ---");
        int[] numbers = {10, 20, 30};

        try {
            System.out.println("Пытаемся получить элемент по индексу 5...");
            int value = numbers[5];
            System.out.println(value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ИСКЛЮЧЕНИЕ: Выход за пределы массива! Индекс 5 не существует.");
        } finally {
            System.out.println("Этот блок выполнится в любом случае (finally).");
        }
    }
}