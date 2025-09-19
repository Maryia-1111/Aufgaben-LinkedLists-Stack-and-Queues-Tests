package at.codersbay.datastructures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntQueueTest {

    @Test
    public void sizeIsZeroForNewQueue() {  // Erstzustand prüfen
        IntQueue queue = new IntQueue();
        assertEquals(0, queue.size());
    }

    @Test
    public void enqueueIncreasesSize() {  // enqueue soll Größe erhöhen
        IntQueue queue = new IntQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(2, queue.size());
    }

    @Test
    public void dequeueReturnsFirstInFirstOut() {   // FIFO-Verhalten prüfen
        IntQueue queue = new IntQueue();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        int first = queue.dequeue();
        int second = queue.dequeue();

        assertEquals(1, first);
        assertEquals(2, second);
        assertEquals(1, queue.size()); // nur 3 war übrig
    }

    @Test
    public void dequeueNReturnsCorrectOrder() {  // Mehrere Elemente auf einmal entnehmen
        IntQueue queue = new IntQueue();
        queue.enqueue(5);
        queue.enqueue(6);
        queue.enqueue(7);
        queue.enqueue(8);

        int[] taken = queue.dequeue(3);
        assertArrayEquals(new int[]{5, 6, 7}, taken);
        assertEquals(1, queue.size()); // nur 8 bleibt
    }

    @Test
    public void dequeueOnEmptyThrows() {   // Leere Queue ist Exception
        IntQueue queue = new IntQueue();
        RuntimeException ex = assertThrows(RuntimeException.class, queue::dequeue);

        assertTrue(ex.getMessage().contains("Queue ist leer"));
    }

    @Test
    public void dequeueMoreThanSizeThrows() {   // n > size wird Exception
        IntQueue queue = new IntQueue();
        queue.enqueue(42);
        RuntimeException ex = assertThrows(RuntimeException.class, () -> queue.dequeue(2));
        assertTrue(ex.getMessage().contains("Queue ist kleiner"));
    }

    @Test
    public void worksWithNegativeAndZeroValues() {   // Werte als String gespeichert → sicherstellen, dass Parsing passt
        IntQueue queue = new IntQueue();
        queue.enqueue(0);
        queue.enqueue(-11);

        assertEquals(0, queue.dequeue());
        assertEquals(-11, queue.dequeue());
        assertEquals(0, queue.size());
    }
}