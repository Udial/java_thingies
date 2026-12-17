public class IntRingStack {
    private int[] arr;
    private int index;
    private int size;

    public IntRingStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException();
        }

        arr = new int[capacity];
        index = 0;
        size = 0;
    }

    public void push(int value) {
        if (isFull()) {
            throw new IllegalStateException();
        }

        arr[index] = value;
        index = (index + 1) % arr.length;
        size++;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }

        index = (index - 1 + arr.length) % arr.length;
        size--;

        return arr[index];
    }

    public int top() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }

        return arr[(index - 1 + arr.length) % arr.length];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == arr.length;
    }
}
