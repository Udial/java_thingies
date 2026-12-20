import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntMinHeapTest {

    // Проверяем пустую кучу
    @Test
    public void testEmpty() {
        IntMinHeap heap = new IntMinHeap();

        assertTrue(heap.isEmpty());
        assertEquals(0, heap.size());

        // Проверяем исключения
        assertThrows(IllegalStateException.class, () -> heap.peek());
        assertThrows(IllegalStateException.class, () -> heap.removeMin());
    }

    // Проверяем порядок элементов
    @Test
    public void testOrder() {
        IntMinHeap heap = new IntMinHeap();

        heap.add(5);
        heap.add(2);
        heap.add(8);
        heap.add(1);

        // Извлекаем числа по возрастанию
        assertEquals(1, heap.peek());
        assertEquals(4, heap.size());

        assertEquals(1, heap.removeMin());
        assertEquals(2, heap.removeMin());
        assertEquals(5, heap.removeMin());
        assertEquals(8, heap.removeMin());

        assertTrue(heap.isEmpty());
    }

    // Проверяем одинаковые элементы
    @Test
    public void testDuplicates() {
        IntMinHeap heap = new IntMinHeap();

        heap.add(5);
        heap.add(2);
        heap.add(2);

        assertEquals(2, heap.removeMin());
        assertEquals(2, heap.removeMin());
        assertEquals(5, heap.removeMin());
    }

    // Проверяем увеличение массива
    @Test
    public void testResize() {
        IntMinHeap heap = new IntMinHeap();

        // Добавляем больше начальной емкости
        for (int i = 20; i > 0; i--) {
            heap.add(i);
        }

        assertEquals(20, heap.size());

        // Проверяем порядок после расширения
        for (int i = 1; i <= 20; i++) {
            assertEquals(i, heap.removeMin());
        }

        assertTrue(heap.isEmpty());
    }

    // Проверяем отрицательные числа
    @Test
    public void testNegative() {
        IntMinHeap heap = new IntMinHeap();

        heap.add(0);
        heap.add(-5);
        heap.add(-10);

        assertEquals(-10, heap.removeMin());
        assertEquals(-5, heap.removeMin());
        assertEquals(0, heap.removeMin());
    }
}
