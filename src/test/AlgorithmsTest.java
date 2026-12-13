package task03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AlgorithmsTest {
    private final int[] sorted = {2, 4, 6, 8, 10};

    @Test
    void binarySearchFindsEveryElement() {
        for (int i = 0; i < sorted.length; i++) {
            assertEquals(i, Algorithms.binarySearch(sorted, sorted[i]));
        }
    }

    @Test
    void binarySearchMissingAndEmpty() {
        assertEquals(-1, Algorithms.binarySearch(sorted, 5));
        assertEquals(-1, Algorithms.binarySearch(sorted, -100));
        assertEquals(-1, Algorithms.binarySearch(sorted, 100));
        assertEquals(-1, Algorithms.binarySearch(new int[]{}, 1));
    }

    @Test
    void linearSearch() {
        int[] a = {5, 3, 9, 3};
        assertEquals(0, Algorithms.linearSearch(a, 5));
        assertEquals(1, Algorithms.linearSearch(a, 3));       // первое вхождение
        assertEquals(-1, Algorithms.linearSearch(a, 7));
        assertEquals(-1, Algorithms.linearSearch(new int[]{}, 7));
    }

    @Test
    void countGreater() {
        int[] a = {1, 5, 3, 8, 5};
        assertEquals(5, Algorithms.countGreater(a, 0));
        assertEquals(1, Algorithms.countGreater(a, 5));       // строго больше: только 8
        assertEquals(3, Algorithms.countGreater(a, 3));       // 5, 8, 5
        assertEquals(0, Algorithms.countGreater(a, 8));
        assertEquals(0, Algorithms.countGreater(new int[]{}, 1));
    }

    @Test
    void isSorted() {
        assertTrue(Algorithms.isSorted(new int[]{}));
        assertTrue(Algorithms.isSorted(new int[]{1}));
        assertTrue(Algorithms.isSorted(new int[]{1, 1, 2}));
        assertFalse(Algorithms.isSorted(new int[]{2, 1}));
        assertFalse(Algorithms.isSorted(new int[]{1, 2, 3, 2}));
    }
}
