package org.example;
public class Main {


    public static void printThreeWords() {
        System.out.println("1. Три слова:");
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
        System.out.println();
    }


    public static void checkSumSign() {
        System.out.println("2. Проверка суммы:");
        int a = 5;
        int b = -3;
        int sum = a + b;

        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
        System.out.println();
    }


    public static void printColor() {
        System.out.println("3. Определение цвета:");
        int value = 75;

        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
        System.out.println();
    }


    public static void compareNumbers() {
        System.out.println("4. Сравнение чисел:");
        int a = 7;
        int b = 12;

        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
        System.out.println();
    }


    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }


    public static void printNumberSign(int number) {
        if (number >= 0) {
            System.out.println(number + " - положительное число");
        } else {
            System.out.println(number + " - отрицательное число");
        }
    }


    public static boolean isNegative(int number) {
        return number < 0;
    }


    public static void printStringMultipleTimes(String text, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(text);
        }
    }


    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }


    public static void invertArray() {
        System.out.println("10. Инвертирование массива:");
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};

        System.out.print("Исходный массив: ");
        printArray(array);

        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                array[i] = 1;
            } else {
                array[i] = 0;
            }
        }

        System.out.print("Инвертированный массив: ");
        printArray(array);
        System.out.println();
    }

    private static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }


    public static void fillArray1To100() {
        System.out.println("11. Массив от 1 до 100:");
        int[] array = new int[100];

        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        System.out.print("Первые 10 элементов: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println("...");
        System.out.println();
    }


    public static void multiplyLessThan6() {
        System.out.println("12. Умножение чисел меньше 6 на 2:");
        int[] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};

        System.out.print("Исходный массив: ");

             for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] *= 2;
            }
        }

        System.out.print("Измененный массив: ");
        printArray(array);
        System.out.println();
    }


    public static void fillDiagonals() {
        System.out.println("13. Заполнение диагоналей единицами:");
        int size = 5;
        int[][] array = new int[size][size];

        for (int i = 0; i < size; i++) {
            array[i][i] = 1;
            array[i][size - 1 - i] = 1;
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static int[] createArray(int len, int initialValue) {
        int[] array = new int[len];
        for (int i = 0; i < len; i++) {
            array[i] = initialValue;
        }
        return array;
    }

     public static void main(String[] args) {
        System.out.println("результат\n");

        // 1
        printThreeWords();

        // 2
        checkSumSign();

        // 3
        printColor();

        // 4
        compareNumbers();

        // 5
        System.out.println("5. Проверка суммы в диапазоне 10-20:");
        System.out.println("Сумма 5 и 7 в диапазоне? " + isSumInRange(5, 7));
        System.out.println("Сумма 10 и 10 в диапазоне? " + isSumInRange(10, 10));
        System.out.println("Сумма 5 и 20 в диапазоне? " + isSumInRange(5, 20));
        System.out.println();

        // 6
        System.out.println("6. Проверка знака числа:");
        printNumberSign(10);
        printNumberSign(-5);
        printNumberSign(0);
        System.out.println();

        // 7
        System.out.println("7. Проверка на отрицательное число:");
        System.out.println("10 отрицательное? " + isNegative(10));
        System.out.println("-5 отрицательное? " + isNegative(-5));
        System.out.println("0 отрицательное? " + isNegative(0));
        System.out.println();

        // 8
        System.out.println("8. Печать строки 3 раза:");
        printStringMultipleTimes("Hello Java!", 3);
        System.out.println();

        // 9
        System.out.println("9. Проверка високосных годов:");
        System.out.println("2020 високосный? " + isLeapYear(2020));
        System.out.println("2021 високосный? " + isLeapYear(2021));
        System.out.println("1900 високосный? " + isLeapYear(1900));
        System.out.println("2000 високосный? " + isLeapYear(2000));
        System.out.println();

        // 10
        invertArray();

        // 11
        fillArray1To100();

        // 12
        multiplyLessThan6();

        // 13
        fillDiagonals();

        // 14
        System.out.println("14. Создание массива:");
        int[] newArray = createArray(8, 42);
        System.out.print("Массив [8 элементов, значение 42]: ");
        printArray(newArray);

        }
}