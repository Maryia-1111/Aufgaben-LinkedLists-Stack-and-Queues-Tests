package at.codersbay.datastructures;

import java.util.Arrays;

public class QueueMain {
    public static void main(String[] args) {
        IntQueue queue = new IntQueue();

        System.out.println("Push: 12, 24, 48:");
        queue.enqueue(12);//fügt ein neues Element hinten in die Schlange ein
        queue.enqueue(24);
        queue.enqueue(48);
        System.out.print("Mit printQueue: ");
        queue.printQueue(); // [12, 24, 48]

        System.out.println("Die Größe der Queue (size): " + queue.size());

        System.out.print("\nDequeue: ");//gibt das erste Element der Schlange zurück und entfernt dieses daraus
        System.out.println(queue.dequeue());
        System.out.print("In der Liste ist danach geblieben: ");
        queue.printQueue();

        System.out.print("\nDequeue(1): ");
        int[] result = queue.dequeue(1);// Array zum löschen
        for (int num : result) {
            System.out.print(num + " ");
        }

        System.out.print("\nQueue sieht danach so aus: ");
        queue.printQueue();

        System.out.print("\nDequeue(letzte Zahl): ");
        int[] result2 = queue.dequeue(1);// Array zum löschen
        for (int num : result2) {
            System.out.print(num + " ");
        }

        System.out.print("\nQueue sieht danach so aus: ");
        queue.printQueue();// []

        System.out.println("\nDequeue auf leerem Queue:");
        try {
            queue.dequeue();
        } catch (RuntimeException e) {
            System.out.println("Fehler erkannt: " + e.getMessage());
        }
    }
}
