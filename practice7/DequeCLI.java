import java.util.Scanner;
import java.util.Locale;

public class DequeCLI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringRingDeque deque = new StringRingDeque();

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();

            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase(Locale.ROOT);

            if (command.equals("ADD_FIRST") ||
                command.equals("ADD_LAST")) {

                if (parts.length != 2) {
                    System.out.println("ERROR");
                    continue;
                }

            } else {
                if (parts.length != 1) {
                    System.out.println("ERROR");
                    continue;
                }
            }

            try {
                switch (command) {
                    case "ADD_FIRST":
                        deque.addFirst(parts[1]);
                        break;

                    case "ADD_LAST":
                        deque.addLast(parts[1]);
                        break;

                    case "REMOVE_FIRST":
                        System.out.println(deque.removeFirst());
                        break;

                    case "REMOVE_LAST":
                        System.out.println(deque.removeLast());
                        break;

                    case "FIRST":
                        System.out.println(deque.first());
                        break;

                    case "LAST":
                        System.out.println(deque.last());
                        break;

                    case "SIZE":
                        System.out.println(deque.size());
                        break;

                    case "EMPTY":
                        if (deque.isEmpty()) {
                            System.out.println("YES");
                        } else {
                            System.out.println("NO");
                        }
                        break;

                    case "EXIT":
                        return;

                    default:
                        System.out.println("ERROR");
                }

            } catch (IllegalStateException e) {
                System.out.println("ERROR");
            }
        }
    }
}
