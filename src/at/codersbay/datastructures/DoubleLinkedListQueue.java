package at.codersbay.datastructures;

class DoubleLinkedListQueue {

    private class Node {
        String value;
        Node next;
        Node prev;

        public Node(String value) {
            this.value = value;
            this.next = null;
            this.prev = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public DoubleLinkedListQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    public void add(String value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public String remove(int index) {
        Node removed = getNode(index);

        if (removed == head) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            } else {
                tail = null;
            }
        } else {
            if (removed.prev != null) {
                removed.prev.next = removed.next;
            }
            if (removed.next != null) {
                removed.next.prev = removed.prev;
            }
            if (removed == tail) {
                tail = removed.prev;
            }
        }

        size--;
        return removed.value;
    }

    public String get(int index) {
        return getNode(index).value;
    }

    public int size() {
        return size;
    }

    private Node getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Ungültiger Index: " + index);
        }

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
