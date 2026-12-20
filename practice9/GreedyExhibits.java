import java.util.Scanner;
import java.util.Arrays;

public class GreedyExhibits {

    // Класс для хранения объекта
    static class Item {
        int weight;
        int value;
        int index;

        // Запоминаем данные объекта
        Item(int weight, int value, int index) {
            this.weight = weight;
            this.value = value;
            this.index = index;
        }
    }

    // Сравниваем объекты по выбранному правилу
    static int compare(Item a, Item b, int rule) {
        int result = 0;

        // Сравниваем по массе
        if (rule == 1) {
            result = Integer.compare(a.weight, b.weight);
        }

        // Сравниваем по пользе
        if (rule == 2) {
            result = Integer.compare(b.value, a.value);
        }

        // Сравниваем отношения без деления
        if (rule == 3) {
            long left = (long) a.value * b.weight;
            long right = (long) b.value * a.weight;

            result = Long.compare(right, left);
        }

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

    // Выбираем объекты жадным алгоритмом
    static void greedy(Item[] items, int W, int rule) {

        // Копируем массив и сортируем по правилу
        Item[] arr = items.clone();
        Arrays.sort(arr, (a, b) -> compare(a, b, rule));

        int totalWeight = 0;
        long totalValue = 0;

        int[] selected = new int[arr.length];
        int count = 0;

        // Добавляем объекты, которые помещаются
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].weight <= W - totalWeight) {
                totalWeight += arr[i].weight;
                totalValue += arr[i].value;

                selected[count] = arr[i].index;
                count++;
            }
        }

        // Выводим массу, пользу и индексы
        System.out.print(totalWeight + " " + totalValue);

        for (int i = 0; i < count; i++) {
            System.out.print(" " + selected[i]);
        }

        System.out.println();
    }

    // Считываем данные и запускаем три стратегии
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int W = sc.nextInt();

        Item[] items = new Item[n];

        // Заполняем массив объектов
        for (int i = 0; i < n; i++) {
            int weight = sc.nextInt();
            int value = sc.nextInt();

            items[i] = new Item(weight, value, i);
        }

        greedy(items, W, 1);
        greedy(items, W, 2);
        greedy(items, W, 3);
    }
}
