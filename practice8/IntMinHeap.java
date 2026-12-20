public class IntMinHeap {
    private int[] arr;
    private int size;

    // Создаем пустую кучу
    public IntMinHeap() {
        arr = new int[8];
        size = 0;
    }

    // Увеличиваем размер массива в два раза
    private void resize() {
        int[] newArr = new int[arr.length * 2];

        // Копируем старые элементы
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;
    }

    // Меняем два элемента местами
    private void swap(int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Добавляем элемент в кучу
    public void add(int value) {
        if (size == arr.length) {
            resize();
        }

        arr[size] = value;
        size++;

        // Поднимаем новый элемент вверх
        siftUp(size - 1);
    }

    // Поднимаем элемент до нужной позиции
    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            // Проверяем порядок элементов
            if (arr[parent] <= arr[index]) {
                break;
            }

            swap(parent, index);
            index = parent;
        }
    }

    // Возвращаем минимальный элемент
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }

        return arr[0];
    }

    // Удаляем и возвращаем минимальный элемент
    public int removeMin() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }

        int min = arr[0];

        // Переносим последний элемент в начало
        arr[0] = arr[size - 1];
        size--;

        // Восстанавливаем порядок кучи
        if (size > 0) {
            siftDown(0);
        }

        return min;
    }

    // Опускаем элемент до нужной позиции
    private void siftDown(int index) {
        while (true) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            int min = index;

            // Проверяем левого потомка
            if (left < size && arr[left] < arr[min]) {
                min = left;
            }

            // Проверяем правого потомка
            if (right < size && arr[right] < arr[min]) {
                min = right;
            }

            // Если порядок правильный, заканчиваем
            if (min == index) {
                break;
            }

            swap(index, min);
            index = min;
        }
    }

    // Возвращаем количество элементов
    public int size() {
        return size;
    }

    // Проверяем, пустая ли куча
    public boolean isEmpty() {
        return size == 0;
    }
}
