
import java.util.Arrays;

public class Task2 {

    public static void radixSort(int[] arr) {
        int max = 0;

        // Находим максимальное число
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Сортируем числа по разрядам
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    public static void countingSort(int[] arr, int exp) {
        // Создаем массив для подсчета цифр
        int[] count = new int[10];

        // Создаем массив для результата
        int[] result = new int[arr.length];

        // Считаем количество каждой цифры
        for (int i = 0; i < arr.length; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }

        // Определяем позиции элементов
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Расставляем числа по нужным позициям
        for (int i = arr.length - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            result[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Копируем результат в исходный массив
        for (int i = 0; i < arr.length; i++) {
            arr[i] = result[i];
        }
    }

    public static void main(String[] args) {
        // Массивы для проверки
        int[] a = {500, 12, 99999999, 42};
        int[] b = {101, 10, 1};

        // Сортируем массивы
        radixSort(a);
        radixSort(b);

        // Выводим результат
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}
