package lists.single;

class Main {
    public static void main(String[] args) {
        LinkedListAufgabe cats = new LinkedListAufgabe();//Klass mit Objekt "cats"
        cats.add("Koksi");
        cats.add("Lilli");
        cats.add("Willi");

        cats.add(1, "Bussi");
        System.out.println(cats);

        System.out.println("Größe der Liste: " + cats.size());
        System.out.println("Zweites Element zeigen: " + cats.get(1));

        cats.remove(2);
        System.out.println(cats);
    }
}

class Node {// Element der Liste
    String value;
    Node next;

    public Node(String value) {//Konstuktor für Node (wenn neue Elemente)
        this.value = value;
        this.next = null;
    }
}

class LinkedListAufgabe {// Liste
    private Node head;//1 Element
    private int size;//wie viele Elemente

    public LinkedListAufgabe(){ //Konstruktor
        head = null;
        size = 0;
    }

    public void add(String value) {// Fügt ein Element ans Ende der Liste hinzu
        Node newNode = new Node(value);//schaffen neue Katze
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public void add(int index, String value) { // Fügt ein Element an der Position index ein
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Ungültiger Index: " + index);
        }

        Node newNode = new Node(value);
        if (index == 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    public int size() { // Gibt die Anzahl der Elemente zurück
        return size;
    }

    public String get(int index) { // Gibt das Element an der Position index zurück
        return checkIndex(index).value;
    }
    public String remove(int index) {
        if (index == 0) {
            String removedValue = head.value;
            head = head.next;
            size--;
            return removedValue;
        } else {
            Node previous = checkIndex(index - 1);
            String removedValue = previous.next.value;
            previous.next = previous.next.next;
            size--;
            return removedValue;
        }
    }

    private Node checkIndex(int index) {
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
            sb.append(current.value);// Hängt den aktuellen Wert an den StringBuilder an
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}