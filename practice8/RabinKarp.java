import java.util.Scanner;

public class RabinKarp {
    private static final long BASE = 31;
    private static final long MOD = 1000000007;

    // Получаем числовой код символа
    private static int charCode(char c) {
        return c - 'a' + 1;
    }

    // Проверяем совпадение символов
    private static boolean check(String text, String pattern, int index) {
        for (int i = 0; i < pattern.length(); i++) {
            if (text.charAt(index + i) != pattern.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    // Ищем первое вхождение подстроки
    public static int search(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        // Проверяем граничные случаи
        if (m > n) {
            return -1;
        }

        if (m == 0) {
            return 0;
        }

        long patternHash = 0;
        long textHash = 0;
        long power = 1;

        // Вычисляем степень основания
        for (int i = 0; i < m - 1; i++) {
            power = (power * BASE) % MOD;
        }

        // Вычисляем хеш образца и первого окна
        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * BASE
                    + charCode(pattern.charAt(i))) % MOD;

            textHash = (textHash * BASE
                    + charCode(text.charAt(i))) % MOD;
        }

        // Перебираем все окна текста
        for (int i = 0; i <= n - m; i++) {

            // При совпадении хешей проверяем символы
            if (textHash == patternHash) {
                if (check(text, pattern, i)) {
                    return i;
                }
            }

            // Переходим к следующему окну
            if (i < n - m) {

                // Убираем первый символ
                textHash = (textHash
                        - charCode(text.charAt(i)) * power) % MOD;

                // Убираем отрицательное значение
                textHash = (textHash + MOD) % MOD;

                // Добавляем следующий символ
                textHash = (textHash * BASE
                        + charCode(text.charAt(i + m))) % MOD;
            }
        }

        // Совпадений нет
        return -1;
    }

    // Считываем строки и выводим результат
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        String pattern = sc.nextLine();

        System.out.println(search(text, pattern));
    }
}
