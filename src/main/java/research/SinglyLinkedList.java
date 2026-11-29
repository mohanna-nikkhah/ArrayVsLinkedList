package research;

public class SinglyLinkedList implements DataStructure {
    private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public SinglyLinkedList(int[] values) {
        head = null;
        size = 0;

        Node last = null;
        for (int value : values) {
            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
            } else {
                last.next = newNode;
            }
            last = newNode;
            size++;
        }
    }

    @Override
    public int search(int value) {
        Node current = head;
        int index = 0;

        while (current != null) {
            if (current.value == value) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    @Override
    public void insert(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid insertion index: " + index);
        }

        Node newNode = new Node(value);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node previous = nodeAt(index - 1);
            newNode.next = previous.next;
            previous.next = newNode;
        }
        size++;
    }

    @Override
    public int delete(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid deletion index: " + index);
        }

        if (index == 0) {
            int deletedValue = head.value;
            head = head.next;
            size--;
            return deletedValue;
        }

        Node previous = nodeAt(index - 1);
        int deletedValue = previous.next.value;
        previous.next = previous.next.next;
        size--;
        return deletedValue;
    }

    private Node nodeAt(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    @Override
    public int size() {
        return size;
    }
}
