import java.util.Scanner;

public class RobotPaths {

    // Подсчитываем количество маршрутов
    static long countPaths(char[][] map, int rows, int cols) {
        long[][] dp = new long[rows][cols];

        // В начальной клетке один способ
        dp[0][0] = 1;

        // Перебираем все клетки карты
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                // Через препятствие пройти нельзя
                if (map[i][j] == '#') {
                    dp[i][j] = 0;
                    continue;
                }

                // Добавляем пути из верхней клетки
                if (i > 0) {
                    dp[i][j] += dp[i - 1][j];
                }

                // Добавляем пути из левой клетки
                if (j > 0) {
                    dp[i][j] += dp[i][j - 1];
                }
            }
        }

        // Возвращаем количество путей до финиша
        return dp[rows - 1][cols - 1];
    }

    // Считываем карту и выводим результат
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        char[][] map = new char[rows][cols];

        // Заполняем карту символами
        for (int i = 0; i < rows; i++) {
            String line = sc.next();

            for (int j = 0; j < cols; j++) {
                map[i][j] = line.charAt(j);
            }
        }

        System.out.println(countPaths(map, rows, cols));
    }
}
