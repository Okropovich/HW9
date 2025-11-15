import java.util.Arrays; // Необходим для метода Arrays.toString()

public class Main {
    public static void main(String[] args) {

        // ===================================
        // 🚀 Задача 1: Объявление массивов
        // ===================================

        // 1. Целочисленный массив, созданный через new
        int[] intArray = new int[3];
        intArray[0] = 1;
        intArray[1] = 2;
        intArray[2] = 3;

        // 2. Массив дробных чисел, заполненный сразу значениями
        double[] doubleArray = {1.57, 7.654, 9.986};

        // 3. Произвольный массив (массив строк)
        String[] stringArray = {"Apple", "Banana", "Cherry", "Date"};

        // ===================================
        // ➡️ Задача 2: Вывод по порядку
        // ===================================
        System.out.println("--- ЗАДАЧА 2: ВЫВОД ПО ПОРЯДКУ ---");

        // Функция вывода (повторяется для каждого массива)
        printArray(intArray);
        printArray(doubleArray);
        printArray(stringArray);

        // ===================================
        // ↩️ Задача 3: Вывод в обратном порядке
        // ===================================
        System.out.println("\n--- ЗАДАЧА 3: ВЫВОД В ОБРАТНОМ ПОРЯДКЕ ---");

        // Функция вывода в обратном порядке (повторяется для каждого массива)
        printArrayReversed(intArray);
        printArrayReversed(doubleArray);
        printArrayReversed(stringArray);

        // ===================================
        // ➕ Задача 4: Преобразование нечетных в четные
        // ===================================
        System.out.println("\n--- ЗАДАЧА 4: ПРЕОБРАЗОВАНИЕ ---");
        System.out.println("Исходный intArray: " + Arrays.toString(intArray));

        for (int i = 0; i < intArray.length; i++) {
            // Проверяем, является ли число нечетным (остаток от деления на 2 не равен 0)
            if (intArray[i] % 2 != 0) {
                // Если нечетное, прибавляем 1 (используем += для оптимизации)
                intArray[i] += 1;
            }
        }

        // Вывод результата преобразования
        System.out.println("Преобразованный intArray: " + Arrays.toString(intArray));
    }

    /**
     * Вспомогательный метод для вывода элементов массива по порядку через запятую.
     * Используется для Задачи 2.
     */
    public static void printArray(Object[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Перегрузка для int[]
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Перегрузка для double[]
    public static void printArray(double[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    /**
     * Вспомогательный метод для вывода элементов массива в обратном порядке через запятую.
     * Используется для Задачи 3.
     */
    public static void printArrayReversed(Object[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Перегрузка для int[]
    public static void printArrayReversed(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Перегрузка для double[]
    public static void printArrayReversed(double[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}