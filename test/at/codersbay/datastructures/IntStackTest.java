package at.codersbay.datastructures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntStackTest {

    @Test
    public void sizeIsZeroForNewStack() {   // Neuer Stack soll leer sein
        IntStack stack = new IntStack();
        assertEquals(0, stack.size());
    }

    @Test
    public void pushIncreasesSize() {  // push soll Größe erhöhen
        IntStack stack = new IntStack();
        stack.push(10);
        stack.push(20);
        assertEquals(2, stack.size());
    }

    @Test
    public void popReturnsLastInFirstOut() {   // LIFO-Verhalten prüfen
        IntStack stack = new IntStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);

        assertEquals(3, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.size()); // nur ein Element übrig
    }

    @Test
    public void popNReturnsCorrectOrder() {    // Mehrere Elemente auf einmal entnehmen
        IntStack stack = new IntStack();
        stack.push(5);
        stack.push(6);
        stack.push(7);
        stack.push(8);

        int[] result = stack.pop(3);
        assertArrayEquals(new int[]{8, 7, 6}, result); // Reihenfolge von oben nach unten
        assertEquals(1, stack.size()); // nur 5 bleibt
    }

    @Test
    public void peekReturnsTopWithoutRemoving() {   // peek soll oberstes Element zurückgeben ohne zu löschen
        IntStack stack = new IntStack();
        stack.push(42);
        stack.push(99);

        assertEquals(99, stack.peek());
        assertEquals(2, stack.size()); // Größe bleibt gleich
    }

    @Test
    public void popOnEmptyThrows() {  // pop bei leerem Stack wird Exception
        IntStack stack = new IntStack();
        assertThrows(RuntimeException.class, stack::pop);
    }

    @Test
    public void peekOnEmptyThrows() {   // peek bei leerem Stack wird Exception
        IntStack stack = new IntStack();
        assertThrows(RuntimeException.class, stack::peek);
    }

    @Test
    public void popMoreThanSizeThrows() {  // n > size wird Exception
        IntStack stack = new IntStack();
        stack.push(1);
        stack.push(2);
        assertThrows(RuntimeException.class, () -> stack.pop(3));
    }

    @Test
    public void worksWithZeroAndNegative() {  // 0 und negative Zahlen korrekt funktionieren
        IntStack stack = new IntStack();
        stack.push(0);
        stack.push(-11);

        assertEquals(-11, stack.pop());
        assertEquals(0, stack.pop());
        assertEquals(0, stack.size());
    }
}