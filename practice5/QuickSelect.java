import java.util.Random;
import java.util.Scanner;

public class QuickSelect {

    static Random random = new Random();

    // находит элемент, который стоял бы на позиции target,
    // если отсортировать массив по убыванию (позиции с 0)
    static int quickSelect(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (true) {
            // опорный элемент выбираем случайно,
            // чтобы на уже отсортированных данных не было долго
            int pivot = arr[left + random.nextInt(right - left + 1)];

            // делим кусок на три части (по убыванию):
            // [left..lt-1] больше pivot, [lt..gt] равны pivot, [gt+1..right] меньше pivot
            int lt = left;
            int gt = right;
            int i = left;
            while (i <= gt) {
                if (arr[i] > pivot) {
                    swap(arr, i, lt);
                    lt++;
                    i++;
                } else if (arr[i] < pivot) {
                    swap(arr, i, gt);
                    gt--;
                } else {
                    i++;
                }
            }

            // смотрим, в какую часть попала нужная позиция
            if (target < lt) {
                right = lt - 1;      // ищем среди больших
            } else if (target > gt) {
                left = gt + 1;       // ищем среди меньших
            } else {
                return pivot;        // попали в равные pivot, это ответ
            }
        }
    }

    // меняет местами два элемента
    static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // место k считается с 1, а индексы с 0, поэтому k - 1
        System.out.println(quickSelect(arr, k - 1));

        sc.close();
    }
}
