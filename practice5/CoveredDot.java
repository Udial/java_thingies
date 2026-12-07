import java.util.Arrays;
import java.util.Scanner;

public class CoveredDot {

    // сколько элементов отсортированного массива <= x (бинарный поиск)
    static int countLessOrEqual(int[] arr, int x) {
        int left = 0;
        int right = arr.length; // ищем первый элемент, который больше x
        while (left < right) {
            int middle = (left + right) / 2;
            if (arr[middle] <= x) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return left; // все элементы до left не больше x
    }

    // сколько элементов отсортированного массива < x
    static int countLess(int[] arr, int x) {
        int left = 0;
        int right = arr.length; // ищем первый элемент, который >= x
        while (left < right) {
            int middle = (left + right) / 2;
            if (arr[middle] < x) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        // начала и концы отрезков храним в разных массивах
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            // на случай, если границы даны в обратном порядке
            starts[i] = Math.min(a, b);
            ends[i] = Math.max(a, b);
        }

        // сортируем начала и концы отдельно
        Arrays.sort(starts);
        Arrays.sort(ends);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m; i++) {
            int point = sc.nextInt();

            // отрезок покрывает точку, если он начался не позже неё
            // и не закончился раньше неё:
            // (начались <= point) - (закончились < point)
            int started = countLessOrEqual(starts, point);
            int finished = countLess(ends, point);

            if (i > 0) {
                sb.append(" ");
            }
            sb.append(started - finished);
        }
        System.out.println(sb);

        sc.close();
    }
}
