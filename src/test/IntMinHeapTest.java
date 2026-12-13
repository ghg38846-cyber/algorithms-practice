package task08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class IntMinHeapTest {
    @Test
    void emptyHeap() {
        IntMinHeap h = new IntMinHeap();
        assertTrue(h.isEmpty());
        assertEquals(0, h.size());
        assertThrows(IllegalStateException.class, h::peek);
        assertThrows(IllegalStateException.class, h::removeMin);
    }

    @Test
    void invalidCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new IntMinHeap(0));
    }

    @Test
    void removesInAscendingOrder() {
        IntMinHeap h = new IntMinHeap();
        for (int v : new int[]{5, 3, 8, 1, 9, 2}) {
            h.add(v);
        }
        assertEquals(1, h.peek());
        assertEquals(6, h.size());
        int[] out = new int[6];
        for (int i = 0; i < 6; i++) {
            out[i] = h.removeMin();
        }
        assertEquals("[1, 2, 3, 5, 8, 9]", Arrays.toString(out));
        assertTrue(h.isEmpty());
    }

    @Test
    void duplicatesAndNegatives() {
        IntMinHeap h = new IntMinHeap();
        for (int v : new int[]{2, 2, -1, 2, -1, 0}) {
            h.add(v);
        }
        assertEquals(-1, h.removeMin());
        assertEquals(-1, h.removeMin());
        assertEquals(0, h.removeMin());
        assertEquals(2, h.removeMin());
        assertEquals(2, h.removeMin());
        assertEquals(2, h.removeMin());
        assertThrows(IllegalStateException.class, h::removeMin);
    }

    @Test
    void arrayGrowsWhenFull() {
        IntMinHeap h = new IntMinHeap(2);
        assertEquals(2, h.capacity());
        h.add(3);
        h.add(2);
        h.add(1);                         // потребовался рост
        assertEquals(4, h.capacity());
        for (int i = 0; i < 100; i++) {
            h.add(100 - i);
        }
        assertTrue(h.capacity() >= 103);
        assertEquals(1, h.removeMin());
        assertEquals(1, h.removeMin());   // 1 из первых трёх и 1 из цикла
    }

    @Test
    void randomizedAgainstSort() {
        Random random = new Random(8);
        int[] values = new int[500];
        IntMinHeap h = new IntMinHeap();
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(100) - 50;
            h.add(values[i]);
        }
        Arrays.sort(values);
        for (int v : values) {
            assertEquals(v, h.removeMin());
        }
    }

    @Test
    void singleElement() {
        IntMinHeap h = new IntMinHeap();
        h.add(7);
        assertEquals(7, h.removeMin());
        assertTrue(h.isEmpty());
        h.add(4);
        assertEquals(4, h.peek());
    }
}
