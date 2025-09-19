package at.codersbay.datastructures;

public class IntQueue {
    private DoubleLinkedListQueue list;

    public IntQueue() {
        list = new DoubleLinkedListQueue();
    }

    public void enqueue(int newElement) {
        list.add(String.valueOf(newElement));
    }

    public void printQueue() {
        System.out.println(list);
    }

    public int size() {
        return list.size();
    }

    public int dequeue() {
        if (list.size() == 0) {
            throw new RuntimeException("Fehler: Queue ist leer.");
        }
        String value = list.remove(0);//vom Anfang löschen
        return Integer.parseInt(value);
    }

    public int[] dequeue(int n) {
        if (n > list.size()) {
            throw new RuntimeException("Fehler: Queue ist kleiner als die gewünschte Anzahl.");
        }

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = Integer.parseInt(list.remove(0));//vom Anfang löschen
        }

        return result;
    }
}