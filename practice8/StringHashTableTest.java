import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringHashTableTest {

    // Проверяем пустую таблицу
    @Test
    public void testEmpty() {
        StringHashTable table = new StringHashTable();

        assertEquals(0, table.size());
        assertNull(table.get("apple"));
        assertFalse(table.containsKey("apple"));
        assertFalse(table.remove("apple"));
    }

    // Проверяем добавление записи
    @Test
    public void testPut() {
        StringHashTable table = new StringHashTable();

        table.put("apple", "red");

        assertEquals("red", table.get("apple"));
        assertTrue(table.containsKey("apple"));
        assertEquals(1, table.size());
    }

    // Проверяем обновление ключа
    @Test
    public void testUpdate() {
        StringHashTable table = new StringHashTable();

        table.put("apple", "red");
        table.put("apple", "green");

        assertEquals("green", table.get("apple"));
        assertEquals(1, table.size());
    }

    // Проверяем коллизии
    @Test
    public void testCollision() {
        StringHashTable table = new StringHashTable();

        // Эти строки имеют одинаковый хеш
        table.put("Aa", "first");
        table.put("BB", "second");

        assertEquals("first", table.get("Aa"));
        assertEquals("second", table.get("BB"));
        assertEquals(2, table.size());
    }

    // Проверяем удаление первого узла
    @Test
    public void testRemoveFirst() {
        StringHashTable table = new StringHashTable();

        // Все ключи попадают в одну корзину
        table.put("a", "1");
        table.put("i", "2");
        table.put("q", "3");

        assertTrue(table.remove("q"));

        assertNull(table.get("q"));
        assertEquals("1", table.get("a"));
        assertEquals("2", table.get("i"));
        assertEquals(2, table.size());
    }

    // Проверяем удаление среднего узла
    @Test
    public void testRemoveMiddle() {
        StringHashTable table = new StringHashTable();

        table.put("a", "1");
        table.put("i", "2");
        table.put("q", "3");

        assertTrue(table.remove("i"));

        assertNull(table.get("i"));
        assertEquals("1", table.get("a"));
        assertEquals("3", table.get("q"));
        assertEquals(2, table.size());
    }

    // Проверяем удаление последнего узла
    @Test
    public void testRemoveLast() {
        StringHashTable table = new StringHashTable();

        table.put("a", "1");
        table.put("i", "2");
        table.put("q", "3");

        assertTrue(table.remove("a"));

        assertNull(table.get("a"));
        assertEquals("2", table.get("i"));
        assertEquals("3", table.get("q"));
        assertEquals(2, table.size());
    }

    // Проверяем отсутствующий ключ
    @Test
    public void testNotFound() {
        StringHashTable table = new StringHashTable();

        table.put("apple", "red");

        assertNull(table.get("pear"));
        assertFalse(table.remove("pear"));
        assertFalse(table.containsKey("pear"));
        assertEquals(1, table.size());
    }

    // Проверяем расширение таблицы
    @Test
    public void testResize() {
        StringHashTable table = new StringHashTable();

        // Добавляем много записей
        for (int i = 0; i < 30; i++) {
            table.put("key" + i, "value" + i);
        }

        assertEquals(30, table.size());

        // Проверяем сохранность записей
        for (int i = 0; i < 30; i++) {
            assertEquals("value" + i, table.get("key" + i));
        }
    }
}
