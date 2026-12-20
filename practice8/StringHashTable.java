public class StringHashTable {

    // Узел связного списка
    private static class Node {
        String key;
        String value;
        Node next;

        // Создаем новый узел
        Node(String key, String value) {
            this.key = key;
            this.value = value;
            next = null;
        }
    }

    private Node[] table;
    private int size;

    // Создаем пустую хеш-таблицу
    public StringHashTable() {
        table = new Node[8];
        size = 0;
    }

    // Получаем индекс корзины по ключу
    private int getIndex(String key) {
        return Math.floorMod(key.hashCode(), table.length);
    }

    // Добавляем или обновляем запись
    public void put(String key, String value) {
        int index = getIndex(key);
        Node current = table[index];

        // Ищем существующий ключ
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }

            current = current.next;
        }

        // Создаем новый узел
        Node node = new Node(key, value);

        // Добавляем узел в начало цепочки
        node.next = table[index];
        table[index] = node;

        size++;

        // Проверяем заполненность таблицы
        if ((double) size / table.length > 0.75) {
            resize();
        }
    }

    // Получаем значение по ключу
    public String get(String key) {
        int index = getIndex(key);
        Node current = table[index];

        // Перебираем узлы цепочки
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }

            current = current.next;
        }

        return null;
    }

    // Удаляем запись по ключу
    public boolean remove(String key) {
        int index = getIndex(key);

        Node current = table[index];
        Node previous = null;

        // Ищем нужный узел
        while (current != null) {
            if (current.key.equals(key)) {

                // Удаляем первый узел цепочки
                if (previous == null) {
                    table[index] = current.next;

                } else {

                    // Удаляем узел внутри цепочки
                    previous.next = current.next;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // Проверяем наличие ключа
    public boolean containsKey(String key) {
        return get(key) != null;
    }

    // Возвращаем количество записей
    public int size() {
        return size;
    }

    // Увеличиваем размер таблицы
    private void resize() {
        Node[] oldTable = table;

        table = new Node[oldTable.length * 2];

        // Перебираем старые корзины
        for (int i = 0; i < oldTable.length; i++) {
            Node current = oldTable[i];

            // Переносим все узлы цепочки
            while (current != null) {
                Node next = current.next;

                // Вычисляем новый индекс
                int index = getIndex(current.key);

                // Добавляем узел в новую корзину
                current.next = table[index];
                table[index] = current;

                current = next;
            }
        }
    }
}
