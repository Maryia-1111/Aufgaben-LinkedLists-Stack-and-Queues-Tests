package at.codersbay.datastructures;

import lists.doubleList.DoubleLinkedList;

class IntStack {

    private DoubleLinkedList list;

    public IntStack() {
        list = new DoubleLinkedList();
    }

    public int size() {
        return list.size();
    }

    public void push(int newElement) {
        list.add(String.valueOf(newElement));//int to String
    }

    public int peek() {
        if (list.size() == 0) {
            throw new RuntimeException("Fehler: Stack ist leer.");
        }
        String value = list.get(list.size() - 1);
        return Integer.parseInt(value);
    }

    public int pop() {
        if (list.size() == 0) {
            throw new RuntimeException("Fehler: Stack ist leer.");
        }
        String value = list.remove(list.size() - 1);
        return Integer.parseInt(value);
    }

    public int[] pop(int n) {
        if (n > list.size()) {
            throw new RuntimeException("Fehler: Stack ist kleiner als die gewünschte Anzahl.");
        }

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = Integer.parseInt(list.remove(list.size() - 1));
        }

        return result;
    }

    public void printStack() {
        System.out.println(list);
    }
}
