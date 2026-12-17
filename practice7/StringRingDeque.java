public class StringRingDeque {
    private String[] arr;
    private int head;
    private int tail;
    private int size;

    public StringRingDeque() {
        arr = new String[500];
        head = 0;
        tail = 0;
        size = 0;
    }

    public void addFirst(String value) {
        if (size == arr.length) {
            throw new IllegalStateException();
        }

        head = (head - 1 + arr.length) % arr.length;
        arr[head] = value;
        size++;
    }

    public void addLast(String value) {
        if (size == arr.length) {
            throw new IllegalStateException();
        }

        arr[tail] = value;
        tail = (tail + 1) % arr.length;
        size++;
    }

    public String removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }

        String value = arr[head];
        arr[head] = null;

        head = (head + 1) % arr.length;
        size--;

        return value;
    }

    public String removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }

        tail = (tail - 1 + arr.length) % arr.length;

        String value = arr[tail];
        arr[tail] = null;

        size--;

        return value;
    }

    public String first() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }

        return arr[head];
    }

    public String last() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }

        return arr[(tail - 1 + arr.length) % arr.length];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
