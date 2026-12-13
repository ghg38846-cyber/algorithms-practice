package task05;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class Task05Test {
    @Test
    void quickSortExample() {
        int[] a = {5, 1, 4, 2, 8, 3};
        QuickSort.sort(a);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 8}, a);
    }

    @Test
    void quickSortEdgeCases() {
        int[] empty = {};
        QuickSort.sort(empty);
        assertArrayEquals(new int[]{}, empty);

        int[] one = {7};
        QuickSort.sort(one);
        assertArrayEquals(new int[]{7}, one);

        int[] dups = {3, 1, 3, 1, 2, 2, 3, 1};
        QuickSort.sort(dups);
        assertArrayEquals(new int[]{1, 1, 1, 2, 2, 3, 3, 3}, dups);

        int[] same = new int[1000];
        Arrays.fill(same, 5);
        QuickSort.sort(same);
        assertArrayEquals(same.clone(), same);

        int[] negatives = {0, -5, 10, -5, Integer.MIN_VALUE, Integer.MAX_VALUE};
        QuickSort.sort(negatives);
        assertArrayEquals(new int[]{Integer.MIN_VALUE, -5, -5, 0, 10, Integer.MAX_VALUE}, negatives);
    }

    @Test
    void quickSortRandomAgainstBuiltIn() {
        Random random = new Random(5);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[random.nextInt(60)];
            for (int i = 0; i < a.length; i++) {
                a[i] = random.nextInt(20) - 10;
            }
            int[] expected = a.clone();
            Arrays.sort(expected);
            QuickSort.sort(a);
            assertArrayEquals(expected, a);
        }
    }

    @Test
    void quickSortLargeSortedAndReversed() {
        int n = 100_000;
        int[] asc = new int[n];
        int[] desc = new int[n];
        for (int i = 0; i < n; i++) {
            asc[i] = i;
            desc[i] = n - i;
        }
        QuickSort.sort(asc);
        QuickSort.sort(desc);
        for (int i = 1; i < n; i++) {
            if (asc[i - 1] > asc[i] || desc[i - 1] > desc[i]) {
                throw new AssertionError("не отсортировано на " + i);
            }
        }
    }

    @Test
    void quickSelectExample() {
        assertEquals(9, QuickSelect.kthLargest(new int[]{10, 4, 8, 7, 9}, 2));
    }

    @Test
    void quickSelectEqualValuesTakeDifferentPlaces() {
        int[] a = {5, 5, 5, 1};
        assertEquals(5, QuickSelect.kthLargest(a.clone(), 1));
        assertEquals(5, QuickSelect.kthLargest(a.clone(), 3));
        assertEquals(1, QuickSelect.kthLargest(a.clone(), 4));
    }

    @Test
    void quickSelectRandomAgainstSort() {
        Random random = new Random(6);
        for (int t = 0; t < 300; t++) {
            int n = 1 + random.nextInt(40);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = random.nextInt(15);
            }
            int[] sorted = a.clone();
            Arrays.sort(sorted);
            for (int k = 1; k <= n; k++) {
                assertEquals(sorted[n - k], QuickSelect.kthLargest(a.clone(), k));
            }
        }
    }

    @Test
    void quickSelectInvalidK() {
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthLargest(new int[]{1, 2}, 0));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthLargest(new int[]{1, 2}, 3));
        assertEquals(42, QuickSelect.kthLargest(new int[]{42}, 1));
    }

    @Test
    void segmentCover() {
        SegmentCover c = new SegmentCover(new int[]{1, 3, 4}, new int[]{5, 7, 4});
        assertEquals(1, c.count(1));
        assertEquals(3, c.count(4));     // [1,5], [3,7], [4,4]
        assertEquals(1, c.count(6));     // только [3,7]
        assertEquals(0, c.count(8));
        assertEquals(0, c.count(0));
        assertEquals(2, c.count(5));     // граница включается: [1,5] и [3,7]
    }

    @Test
    void segmentCoverNoSegmentsAndBruteForce() {
        assertEquals(0, new SegmentCover(new int[]{}, new int[]{}).count(3));

        Random random = new Random(7);
        int n = 30;
        int[] l = new int[n];
        int[] r = new int[n];
        for (int i = 0; i < n; i++) {
            int x = random.nextInt(30);
            int y = random.nextInt(30);
            l[i] = Math.min(x, y);
            r[i] = Math.max(x, y);
        }
        SegmentCover c = new SegmentCover(l, r);
        for (int p = -2; p < 33; p++) {
            int expected = 0;
            for (int i = 0; i < n; i++) {
                if (l[i] <= p && p <= r[i]) {
                    expected++;
                }
            }
            assertEquals(expected, c.count(p), "точка " + p);
        }
    }
}
