package task08;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class RabinKarpTest {
    @Test
    void findAllExample() {
        assertEquals(List.of(0, 2), RabinKarp.findAll("ababa", "aba"));
    }

    @Test
    void firstAfterPosition() {
        assertEquals(2, RabinKarp.findFirstAfter("ababa", "aba", 0));   // 0 не годится: начало строго после p
        assertEquals(0, RabinKarp.findFirstAfter("ababa", "aba", -1));
        assertEquals(-1, RabinKarp.findFirstAfter("ababa", "aba", 2));
        assertEquals(-1, RabinKarp.findFirstAfter("ababa", "zzz", 0));
    }

    @Test
    void patternLongerThanTextOrEmpty() {
        assertEquals(List.of(), RabinKarp.findAll("ab", "abc"));
        assertEquals(List.of(), RabinKarp.findAll("", "a"));
        assertEquals(List.of(), RabinKarp.findAll("abc", ""));
        assertEquals(-1, RabinKarp.findFirstAfter("ab", "abc", 0));
    }

    @Test
    void patternEqualsTextAndSingleChar() {
        assertEquals(List.of(0), RabinKarp.findAll("abc", "abc"));
        assertEquals(List.of(0, 2, 4), RabinKarp.findAll("ababa", "a"));
    }

    @Test
    void overlappingMatches() {
        assertEquals(List.of(0, 1, 2, 3), RabinKarp.findAll("aaaaa", "aa"));
    }

    @Test
    void matchesNaiveSearchOnLongInput() {
        StringBuilder sb = new StringBuilder();
        java.util.Random random = new java.util.Random(9);
        for (int i = 0; i < 5000; i++) {
            sb.append((char) ('a' + random.nextInt(2)));
        }
        String text = sb.toString();
        String pattern = "abbab";
        List<Integer> expected = new java.util.ArrayList<>();
        for (int i = text.indexOf(pattern); i >= 0; i = text.indexOf(pattern, i + 1)) {
            expected.add(i);
        }
        assertEquals(expected, RabinKarp.findAll(text, pattern));
    }
}
