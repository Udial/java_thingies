import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class BlockSort {

    // блочная (корзинная) сортировка для чисел из [0, 1)
    static void bucketSort(double[] arr) {
        int n = arr.length;
        if (n == 0) {
            return;
        }

        // создаём n пустых корзин
        ArrayList<ArrayList<Double>> buckets = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        // раскладываем числа по корзинам: число x попадает в корзину (int)(x * n)
        // например, при n = 4: 0.05 -> 0, 0.35 -> 1, 0.55 -> 2, 0.95 -> 3
        for (int i = 0; i < n; i++) {
            int index = (int) (arr[i] * n);
            buckets.get(index).add(arr[i]);
        }

        // сортируем каждую корзину вставками и выписываем всё подряд обратно
        int pos = 0;
        for (int b = 0; b < n; b++) {
            ArrayList<Double> bucket = buckets.get(b);
            insertionSort(bucket);
            for (int i = 0; i < bucket.size(); i++) {
                arr[pos] = bucket.get(i);
                pos++;
            }
        }
    }

    // сортировка вставками: в корзине обычно 0-2 элемента, поэтому это быстро
    static void insertionSort(ArrayList<Double> list) {
        for (int i = 1; i < list.size(); i++) {
            double current = list.get(i);
            int j = i - 1;
            // сдвигаем вправо все элементы, которые больше текущего
            while (j >= 0 && list.get(j) > current) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, current);
        }
    }

    public static void main(String[] args) {
        // примеры из задания
        double[] test1 = {0.55, 0.05, 0.95, 0.35};
        bucketSort(test1);
        System.out.println(Arrays.toString(test1));

        double[] test2 = {0.12, 0.13, 0.90};
        bucketSort(test2);
        System.out.println(Arrays.toString(test2));

        // проверка корректности на миллионе случайных чисел:
        // сравниваем с встроенной сортировкой (она нужна только для проверки)
        Random random = new Random();
        double[] big = new double[1_000_000];
        for (int i = 0; i < big.length; i++) {
            big[i] = random.nextDouble(); // равномерно в [0, 1)
        }
        double[] expected = big.clone();
        Arrays.sort(expected);

        long start = System.nanoTime();
        bucketSort(big);
        long end = System.nanoTime();

        System.out.println("Проверка на 1 000 000 чисел: " + (Arrays.equals(big, expected) ? "OK" : "ОШИБКА"));
        System.out.println("Время: " + (end - start) / 1_000_000 + " мс");
    }
}
