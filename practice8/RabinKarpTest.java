import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RabinKarpTest {

    // Проверяем первое вхождение
    @Test
    public void testFirst() {
        assertEquals(0, RabinKarp.search("ababa", "aba"));
    }

    // Проверяем вхождение в середине
    @Test
    public void testMiddle() {
        assertEquals(2, RabinKarp.search("abcdef", "cd"));
    }

    // Проверяем вхождение в конце
    @Test
    public void testLast() {
        assertEquals(4, RabinKarp.search("abcdef", "ef"));
    }

    // Проверяем отсутствие совпадений
    @Test
    public void testNotFound() {
        assertEquals(-1, RabinKarp.search("abcde", "xyz"));
    }

    // Проверяем слишком длинный образец
    @Test
    public void testLongPattern() {
        assertEquals(-1, RabinKarp.search("abc", "abcdef"));
    }

    // Проверяем одинаковые строки
    @Test
    public void testEqual() {
        assertEquals(0, RabinKarp.search("abc", "abc"));
    }

    // Проверяем повторяющиеся символы
    @Test
    public void testRepeated() {
        assertEquals(0, RabinKarp.search("aaaaa", "aaa"));
    }

    // Проверяем пустые строки
    @Test
    public void testEmpty() {
        assertEquals(0, RabinKarp.search("abc", ""));
        assertEquals(-1, RabinKarp.search("", "a"));
    }
}
