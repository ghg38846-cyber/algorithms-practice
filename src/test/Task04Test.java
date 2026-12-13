package task04;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Task04Test {
    // ---------- минимальное расстояние ----------
    @Test
    void nearestExample() {
        int[] a = {10, 20, 35, 50};
        assertEquals(3, NearestElement.minDistance(a, 32));
        assertEquals(0, NearestElement.minDistance(a, 35));
        assertEquals(10, NearestElement.minDistance(a, 0));      // левее всех
        assertEquals(100, NearestElement.minDistance(a, 150));   // правее всех
    }

    @Test
    void nearestEdgeCases() {
        assertEquals(4, NearestElement.minDistance(new int[]{5}, 9));
        assertEquals(0, NearestElement.minDistance(new int[]{1, 1, 1}, 1));
        assertEquals(2L * Integer.MAX_VALUE,
                NearestElement.minDistance(new int[]{Integer.MAX_VALUE}, -Integer.MAX_VALUE));
        assertThrows(IllegalArgumentException.class, () -> NearestElement.minDistance(new int[]{}, 1));
    }

    // ---------- SortedArray ----------
    @Test
    void sortedArrayExampleFromStatement() {
        SortedArray s = new SortedArray(new int[]{600, 540, 720, 600, 900});
        assertEquals("540 600 600 720 900", s.toString());
        s.add(660);
        assertTrue(s.contains(720));
        assertEquals(4, s.countRange(600, 720));
        assertTrue(s.remove(600));
        assertEquals("540 600 660 720 900", s.toString());
    }

    @Test
    void sortedArrayDuplicatesAndMissing() {
        SortedArray s = new SortedArray();
        s.add(5);
        s.add(5);
        s.add(5);
        assertEquals(3, s.size());
        assertTrue(s.remove(5));
        assertEquals(2, s.size());                // удаляется ровно одно вхождение
        assertFalse(s.remove(7));                 // отсутствующий
        assertFalse(s.contains(7));
        assertEquals(0, s.countRange(10, 1));     // L > R
        assertEquals(2, s.countRange(5, 5));
    }

    @Test
    void sortedArrayEmptyAndGrowth() {
        SortedArray s = new SortedArray();
        assertEquals("", s.toString());
        assertFalse(s.contains(1));
        assertFalse(s.remove(1));
        assertEquals(0, s.countRange(0, 100));
        for (int i = 100; i > 0; i--) {           // больше начальной ёмкости 8, в обратном порядке
            s.add(i);
        }
        assertEquals(100, s.size());
        for (int i = 0; i < 100; i++) {
            assertEquals(i + 1, s.get(i));
        }
        assertThrows(IndexOutOfBoundsException.class, () -> s.get(100));
    }

    // ---------- сортировка вставками ----------
    @Test
    void insertionSortExample() {
        int[] a = {5, 4, 1, 3, 2};
        InsertionSortWithMetrics.Metrics m = InsertionSortWithMetrics.sort(a);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, a);
        assertEquals(10, m.comparisons());
        assertEquals(8, m.shifts());
        assertEquals(4, m.insertions());
    }

    @Test
    void insertionSortSortedAndEmpty() {
        int[] sorted = {1, 2, 3, 4};
        InsertionSortWithMetrics.Metrics m = InsertionSortWithMetrics.sort(sorted);
        assertEquals(3, m.comparisons());         // лучший случай: n - 1 сравнений
        assertEquals(0, m.shifts());
        assertEquals(3, m.insertions());

        InsertionSortWithMetrics.Metrics e = InsertionSortWithMetrics.sort(new int[]{});
        assertEquals(0, e.comparisons());
        assertEquals(0, e.insertions());

        int[] reversed = {4, 3, 2, 1};            // худший случай: n(n-1)/2 сдвигов
        assertEquals(6, InsertionSortWithMetrics.sort(reversed).shifts());
    }

    // ---------- сортировка выбором (контейнеры) ----------
    @Test
    void containerSortExample() {
        int[] w = {8, 3, 6, 1};
        ContainerSelectionSort.Metrics m = ContainerSelectionSort.sort(w);
        assertArrayEquals(new int[]{1, 3, 6, 8}, w);
        assertEquals(6, m.comparisons());
        assertEquals(1, m.swaps());
        assertEquals(7, m.operations());
    }

    @Test
    void containerSortEdgeCases() {
        int[] one = {42};
        assertEquals(0, ContainerSelectionSort.sort(one).operations());
        int[] same = {2, 2, 2};
        assertEquals(0, ContainerSelectionSort.sort(same).swaps());
        int[] empty = {};
        assertEquals(0, ContainerSelectionSort.sort(empty).operations());
    }
}
