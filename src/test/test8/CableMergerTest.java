package task08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CableMergerTest {
    @Test
    void classicExample() {
        // 2+3=5 -> 4+5=9 -> 6+9=15; 5+9+15 = 29
        assertEquals(29, CableMerger.minCost(new int[]{4, 3, 2, 6}));
    }

    @Test
    void edgeCases() {
        assertEquals(0, CableMerger.minCost(new int[]{}));
        assertEquals(0, CableMerger.minCost(new int[]{10}));
        assertEquals(7, CableMerger.minCost(new int[]{3, 4}));
        assertEquals(0, CableMerger.minCost(new int[]{0, 0, 0}));
    }

    @Test
    void duplicates() {
        // 1+1=2; 1+1=2; 2+2=4 -> 2+2+4 = 8
        assertEquals(8, CableMerger.minCost(new int[]{1, 1, 1, 1}));
    }

    @Test
    void negativeLengthRejected() {
        assertThrows(IllegalArgumentException.class, () -> CableMerger.minCost(new int[]{1, -2}));
    }

    @Test
    void totalCostDoesNotOverflowInt() {
        int[] lengths = new int[1000];
        java.util.Arrays.fill(lengths, 1_000_000);
        long cost = CableMerger.minCost(lengths);
        assertEquals(true, cost > Integer.MAX_VALUE);
    }

    @Test
    void mergedLengthOverflowDetected() {
        assertThrows(ArithmeticException.class,
                () -> CableMerger.minCost(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}));
    }
}
