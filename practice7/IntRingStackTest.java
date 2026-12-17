import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntRingStackTest {

    @Test
    public void testEmpty() {
        IntRingStack stack = new IntRingStack(3);

        assertTrue(stack.isEmpty());
        assertFalse(stack.isFull());
        assertEquals(0, stack.size());

        assertThrows(IllegalStateException.class, () -> stack.pop());
        assertThrows(IllegalStateException.class, () -> stack.top());
    }

    @Test
    public void testFull() {
        IntRingStack stack = new IntRingStack(2);

        stack.push(10);
        stack.push(20);

        assertTrue(stack.isFull());
        assertEquals(2, stack.size());

        assertThrows(IllegalStateException.class, () -> stack.push(30));

        assertEquals(20, stack.top());
        assertEquals(2, stack.size());
    }

    @Test
    public void testLifo() {
        IntRingStack stack = new IntRingStack(3);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(30, stack.top());
        assertEquals(3, stack.size());
        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());

        assertTrue(stack.isEmpty());
    }

    @Test
    public void testRing() {
        IntRingStack stack = new IntRingStack(2);

        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.pop());

        stack.push(30);

        assertEquals(30, stack.pop());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> new IntRingStack(0));
    }
}
