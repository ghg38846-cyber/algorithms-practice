package task02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class Task02Test {
    @Test
    void bishopColor() {
        assertTrue(BishopColor.sameColor("d4", "f6"));
        assertFalse(BishopColor.sameColor("d4", "e4"));
        assertTrue(BishopColor.sameColor("a1", "h8"));     // обе тёмные
        assertFalse(BishopColor.sameColor("a1", "h1"));
        assertTrue(BishopColor.sameColor("D4", "f6"));     // регистр не важен
    }

    @Test
    void bishopColorInvalidCell() {
        assertThrows(IllegalArgumentException.class, () -> BishopColor.sameColor("i1", "a1"));
        assertThrows(IllegalArgumentException.class, () -> BishopColor.sameColor("a9", "a1"));
        assertThrows(IllegalArgumentException.class, () -> BishopColor.sameColor("a", "a1"));
        assertThrows(IllegalArgumentException.class, () -> BishopColor.sameColor(null, "a1"));
    }

    @Test
    void histogram() {
        assertEquals(List.of("===", "="), Histogram.build(new int[]{3, 1}));
        assertEquals(List.of("", "=="), Histogram.build(new int[]{0, 2}));
        assertEquals(List.of(), Histogram.build(new int[]{}));
        assertThrows(IllegalArgumentException.class, () -> Histogram.build(new int[]{-1}));
    }

    @Test
    void commonElements() {
        assertEquals(2, CommonElements.countCommon(new int[]{1, 2, 7, 9}, new int[]{2, 4, 7}));
        assertEquals(0, CommonElements.countCommon(new int[]{}, new int[]{1}));
        assertEquals(1, CommonElements.countCommon(new int[]{5, 5, 5}, new int[]{5, 5}));
        assertEquals(3, CommonElements.countCommon(new int[]{3, 1, 2}, new int[]{2, 3, 1}));
    }
}
