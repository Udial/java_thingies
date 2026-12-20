import java.util.Scanner;
import java.util.Arrays;

public class MedicalKnapsack {

    // Класс для хранения медицинского комплекта
    static class Item {
        int weight;
        int value;
        int index;

        // Запоминаем данные комплекта
        Item(int weight, int value, int index) {
            this.weight = weight;
            this.value = value;
            this.index = index;
        }
    }

    // Сравниваем комплекты по отношению пользы к массе
    static int compare(Item a, Item b) {
        long left = (long) a.value * b.weight;
        long right = (long) b.value * a.weight;

        int result = Long.compare(right, left);

        // При равенстве выбираем меньшую массу
        if (result == 0) {
            result = Integer.compare(a.weight, b.weight);
        }

        // При равной массе выбираем меньший индекс
        if (result == 0) {
            result = Integer.compare(a.index, b.index);
        }

        return result;
    }

    // Решаем задачу жадным алгоритмом
    static void greedy(Item[] items, int W) {
        Item[] arr = items.clone();

        // Сортируем по отношению пользы к массе
        Arrays.sort(arr, (a, b) -> compare(a, b));

        int totalWeight = 0;
        long totalValue = 0;

        int[] selected = new int[arr.length];
        int count = 0;

        // Выбираем комплекты, которые помещаются
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].weight <= W - totalWeight) {
                totalWeight += arr[i].weight;
                totalValue += arr[i].value;

                selected[count] = arr[i].index;
                count++;
            }
        }

        // Выводим результат жадного алгоритма
        printResult(totalWeight, totalValue, selected, count);
    }

    // Решаем задачу методом рюкзака 0/1
    static void knapsack(Item[] items, int W) {
        int n = items.length;

        long[][] dp = new long[n + 1][W + 1];

        // Перебираем все комплекты
        for (int i = 1; i <= n; i++) {
            int weight = items[i - 1].weight;
            int value = items[i - 1].value;

            // Перебираем возможную вместимость
            for (int w = 0; w <= W; w++) {

                // Не берем текущий комплект
                dp[i][w] = dp[i - 1][w];

                // Проверяем, можно ли взять комплект
                if (weight <= w) {
                    long newValue = dp[i - 1][w - weight] + value;

                    // Выбираем более выгодный вариант
                    if (newValue > dp[i][w]) {
                        dp[i][w] = newValue;
                    }
                }
            }
        }

        int[] selected = new int[n];
        int count = 0;
        int totalWeight = 0;
        int w = W;

        // Восстанавливаем выбранные комплекты
        for (int i = n; i > 0; i--) {

            // Проверяем, был ли взят комплект
            if (dp[i][w] != dp[i - 1][w]) {
                selected[count] = items[i - 1].index;
                count++;

                totalWeight += items[i - 1].weight;

                // Уменьшаем оставшуюся вместимость
                w -= items[i - 1].weight;
            }
        }

        // Сортируем выбранные индексы
        Arrays.sort(selected, 0, count);

        // Выводим оптимальный результат
        printResult(totalWeight, dp[n][W], selected, count);
    }

    // Выводим массу, пользу и индексы
    static void printResult(int weight, long value,
                            int[] selected, int count) {

        System.out.print(weight + " " + value);

        for (int i = 0; i < count; i++) {
            System.out.print(" " + selected[i]);
        }

        System.out.println();
    }

    // Считываем данные и запускаем два алгоритма
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int W = sc.nextInt();

        Item[] items = new Item[n];

        // Заполняем массив комплектов
        for (int i = 0; i < n; i++) {
            int weight = sc.nextInt();
            int value = sc.nextInt();

            items[i] = new Item(weight, value, i);
        }

        greedy(items, W);
        knapsack(items, W);
    }
}
