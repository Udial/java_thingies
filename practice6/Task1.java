import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;

public class Task1 {

    public static void bucketSort(double[] arr) {
        int n = arr.length;

        // Создаем список корзин
        ArrayList<ArrayList<Double>> buckets = new ArrayList<>();

        // Создаем пустые корзины
        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        // Распределяем числа по корзинам
        for (int i = 0; i < n; i++) {
            int index = (int) (arr[i] * n);
            buckets.get(index).add(arr[i]);
        }

        // Сортируем каждую корзину
        for (int i = 0; i < n; i++) {
            Collections.sort(buckets.get(i));
        }

        int k = 0;

        // Записываем числа обратно в массив
        for (int i = 0; i < n; i++) {
            for (double number : buckets.get(i)) {
                arr[k] = number;
                k++;
            }
        }
    }

    public static void main(String[] args) {
        // Массивы для проверки
        double[] a = {0.55, 0.05, 0.95, 0.35};
        double[] b = {0.12, 0.13, 0.90};

        // Сортируем массивы
        bucketSort(a);
        bucketSort(b);

        // Выводим результат
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}
