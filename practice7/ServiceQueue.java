import java.util.Scanner;

public class ServiceQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();

        int[] queue = new int[q];

        int head = 0;
        int tail = 0;

        for (int i = 0; i < q; i++) {
            String command = sc.next();

            if (command.equals("ARRIVE")) {
                int id = sc.nextInt();

                queue[tail] = id;
                tail++;

            } else if (command.equals("SERVE")) {
                if (head == tail) {
                    System.out.println("EMPTY");
                } else {
                    System.out.println(queue[head]);
                    head++;
                }
            }
        }
    }
}
