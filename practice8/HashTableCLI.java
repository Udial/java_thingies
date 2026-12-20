import java.util.Scanner;

public class HashTableCLI {

    // Считываем и выполняем команды
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringHashTable table = new StringHashTable();

        int q = sc.nextInt();
        sc.nextLine();

        // Перебираем все команды
        for (int i = 0; i < q; i++) {
            String line = sc.nextLine().trim();

            // Проверяем пустую строку
            if (line.isEmpty()) {
                System.out.println("ERROR");
                continue;
            }

            // Разделяем команду на слова
            String[] parts = line.split("\\s+");
            String command = parts[0];

            switch (command) {

                // Добавляем или обновляем запись
                case "PUT":
                    if (parts.length != 3) {
                        System.out.println("ERROR");
                    } else {
                        table.put(parts[1], parts[2]);
                        System.out.println("OK");
                    }
                    break;

                // Получаем значение
                case "GET":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        String value = table.get(parts[1]);

                        if (value == null) {
                            System.out.println("NOT FOUND");
                        } else {
                            System.out.println(value);
                        }
                    }
                    break;

                // Удаляем запись
                case "REMOVE":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        if (table.remove(parts[1])) {
                            System.out.println("OK");
                        } else {
                            System.out.println("NOT FOUND");
                        }
                    }
                    break;

                // Проверяем наличие ключа
                case "HAS":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        if (table.containsKey(parts[1])) {
                            System.out.println("YES");
                        } else {
                            System.out.println("NO");
                        }
                    }
                    break;

                // Выводим количество записей
                case "SIZE":
                    if (parts.length != 1) {
                        System.out.println("ERROR");
                    } else {
                        System.out.println(table.size());
                    }
                    break;

                // Обрабатываем неизвестную команду
                default:
                    System.out.println("ERROR");
            }
        }
    }
}
