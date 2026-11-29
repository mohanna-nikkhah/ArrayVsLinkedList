package research;

public class IntArrayStructure implements DataStructure {
    private final int[] data;
    private int size;

    public IntArrayStructure(int[] values, int capacity) {
        if (capacity < values.length) {
            throw new IllegalArgumentException("Capacity must be at least the number of values.");
        }
        data = new int[capacity];
        System.arraycopy(values, 0, data, 0, values.length);
        size = values.length;
    }

    @Override
    public int search(int value) {
        for (int i = 0; i < size; i++) {
            if (data[i] == value) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void insert(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid insertion index: " + index);
        }
        if (size == data.length) {
            throw new IllegalStateException("Array capacity is full.");
        }

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = value;
        size++;
    }

    @Override
    public int delete(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid deletion index: " + index);
        }

        int deletedValue = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        return deletedValue;
    }

    @Override
    public int size() {
        return size;
    }
}