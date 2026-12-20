import java.util.Scanner;

public class TopK {

    // Находим k наибольших чисел
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        IntMinHeap heap = new IntMinHeap();

        // Считываем числа по одному
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();

            if (k == 0) {
                continue;
            }

            // Заполняем кучу до k элементов
            if (heap.size() < k) {
                heap.add(value);

            } else if (value > heap.peek()) {

                // Заменяем минимальный элемент
                heap.removeMin();
                heap.add(value);
            }
        }

        // Выводим элементы по возрастанию
        while (!heap.isEmpty()) {
            System.out.print(heap.removeMin());

            if (!heap.isEmpty()) {
                System.out.print(" ");
            }
        }

        System.out.println();
    }
}
