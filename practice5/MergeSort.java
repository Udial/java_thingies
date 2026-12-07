import java.util.Scanner;

public class MergeSort {

    // сортировка слиянием части массива от left до right (включительно)
    static void mergeSort(int[] arr, int[] temp, int left, int right) {
        // кусок из одного элемента уже отсортирован
        if (left >= right) {
            return;
        }

        // делим кусок пополам и сортируем каждую половину
        int middle = (left + right) / 2;
        mergeSort(arr, temp, left, middle);
        mergeSort(arr, temp, middle + 1, right);

        // сливаем две отсортированные половины
        merge(arr, temp, left, middle, right);
    }

    // слияние: arr[left..middle] и arr[middle+1..right] уже отсортированы
    static void merge(int[] arr, int[] temp, int left, int middle, int right) {
        int i = left;        // указатель по левой половине
        int j = middle + 1;  // указатель по правой половине
        int k = left;        // куда кладём во временный массив

        // берём меньший из двух текущих элементов
        while (i <= middle && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // дописываем остатки левой половины
        while (i <= middle) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        // дописываем остатки правой половины
        while (j <= right) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        // копируем результат обратно в основной массив
        for (int p = left; p <= right; p++) {
            arr[p] = temp[p];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // читаем массив
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // временный массив для слияния, создаём один раз
        int[] temp = new int[n];
        mergeSort(arr, temp, 0, n - 1);

        // собираем ответ в одну строку (так быстрее, чем печатать по одному)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(arr[i]);
        }
        System.out.println(sb);

        sc.close();
    }
}
