
import java.util.Arrays;

public class Task3 {

    public static void countingSort(int[] arr) {
        // Создаем массив для подсчета возрастов от 0 до 120
        int[] count = new int[121];

        // Считаем количество повторений каждого возраста
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // Индекс для записи в исходный массив
        int index = 0;

        // Перебираем все возможные возраста
        for (int i = 0; i < count.length; i++) {

            // Записываем числа с учетом повторений
            while (count[i] > 0) {
                arr[index] = i;
                index++;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        // Массивы для проверки
        int[] a = {18, 65, 4, 65, 32};
        int[] b = {0, 120, 7, 7};

        // Сортируем массивы
        countingSort(a);
        countingSort(b);

        // Выводим результат
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}
