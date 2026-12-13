package task07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RingDequeTest {
    @Test
    void invalidCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new RingDeque(0));
        assertThrows(IllegalArgumentException.class, () -> new RingDeque(-3));
    }

    @Test
    void emptyOperationsThrow() {
        RingDeque d = new RingDeque(3);
        assertTrue(d.isEmpty());
        assertThrows(IllegalStateException.class, d::removeFirst);
        assertThrows(IllegalStateException.class, d::removeLast);
        assertThrows(IllegalStateException.class, d::first);
        assertThrows(IllegalStateException.class, d::last);
        assertThrows(IndexOutOfBoundsException.class, () -> d.get(0));
    }

    @Test
    void fullDequeRejectsInsertions() {
        RingDeque d = new RingDeque(2);
        d.addLast(1);
        d.addFirst(2);
        assertTrue(d.isFull());
        assertThrows(IllegalStateException.class, () -> d.addLast(3));
        assertThrows(IllegalStateException.class, () -> d.addFirst(3));
        assertEquals(2, d.size());               // структура не изменилась
        assertEquals(2, d.first());
        assertEquals(1, d.last());
    }

    @Test
    void behavesAsQueueAndStack() {
        RingDeque d = new RingDeque(5);
        d.addLast(1);
        d.addLast(2);
        d.addLast(3);
        assertEquals(1, d.removeFirst());        // FIFO
        assertEquals(2, d.removeFirst());
        d.addLast(4);
        d.addLast(5);
        assertEquals(5, d.removeLast());         // LIFO
        assertEquals(4, d.removeLast());
    }

    @Test
    void indexesWrapAroundTheArray() {
        RingDeque d = new RingDeque(4);
        d.addFirst(10);                          // head переходит с 0 на 3 (циклический переход назад)
        d.addFirst(20);
        d.addLast(30);                           // записывается в начало массива
        d.addLast(40);
        assertTrue(d.isFull());
        assertEquals(20, d.get(0));
        assertEquals(10, d.get(1));
        assertEquals(30, d.get(2));
        assertEquals(40, d.get(3));
        assertEquals(20, d.removeFirst());
        d.addLast(50);                           // переход вперёд через конец массива
        assertEquals(10, d.first());
        assertEquals(50, d.last());
        assertEquals(50, d.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> d.get(4));
        assertThrows(IndexOutOfBoundsException.class, () -> d.get(-1));
    }

    @Test
    void manyCyclesKeepOrder() {
        RingDeque d = new RingDeque(3);
        for (int i = 0; i < 100; i++) {
            d.addLast(i);
            assertEquals(i, d.removeFirst());
        }
        assertTrue(d.isEmpty());
        assertFalse(d.isFull());
    }
}
