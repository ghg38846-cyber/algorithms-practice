package task08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StringHashTableTest {
    @Test
    void initialCapacityAtLeastEight() {
        assertEquals(8, new StringHashTable().capacity());
        assertEquals(8, new StringHashTable(2).capacity());
        assertEquals(20, new StringHashTable(20).capacity());
    }

    @Test
    void putGetAndMissing() {
        StringHashTable t = new StringHashTable();
        t.put("apple", "red");
        assertEquals("red", t.get("apple"));
        assertNull(t.get("pear"));
        assertTrue(t.containsKey("apple"));
        assertFalse(t.containsKey("pear"));
        assertEquals(1, t.size());
    }

    @Test
    void updateDoesNotGrowSize() {
        StringHashTable t = new StringHashTable();
        t.put("k", "v1");
        t.put("k", "v2");
        assertEquals(1, t.size());
        assertEquals("v2", t.get("k"));
    }

    @Test
    void collidingKeysShareBucket() {
        // "Aa" и "BB" имеют одинаковый хеш (2112)
        assertEquals(StringHashTable.hash("Aa"), StringHashTable.hash("BB"));
        StringHashTable t = new StringHashTable();
        t.put("Aa", "1");
        t.put("BB", "2");
        assertEquals(2, t.size());
        assertEquals("1", t.get("Aa"));
        assertEquals("2", t.get("BB"));
    }

    /** Три ключа с одним хешем: "AaAa", "AaBB", "BBAa" (и ещё "BBBB"). Цепочка: BBBB -> BBAa -> AaBB -> AaAa. */
    @Test
    void removeFirstMiddleLastNodeOfChain() {
        StringHashTable t = new StringHashTable();
        String[] keys = {"AaAa", "AaBB", "BBAa", "BBBB"};
        for (String k : keys) {
            t.put(k, "v" + k);
        }
        assertEquals(4, t.size());
        assertTrue(t.remove("BBBB"));       // голова цепочки (добавлен последним)
        assertTrue(t.remove("AaBB"));       // середина
        assertTrue(t.remove("AaAa"));       // хвост (добавлен первым)
        assertEquals(1, t.size());
        assertEquals("vBBAa", t.get("BBAa"));
        assertNull(t.get("AaBB"));
        assertTrue(t.remove("BBAa"));
        assertEquals(0, t.size());
    }

    @Test
    void removeMissingKey() {
        StringHashTable t = new StringHashTable();
        assertFalse(t.remove("nothing"));
        t.put("a", "1");
        assertFalse(t.remove("b"));
        assertEquals(1, t.size());
    }

    @Test
    void resizeDoublesAndKeepsEntries() {
        StringHashTable t = new StringHashTable();
        for (int i = 0; i < 6; i++) {
            t.put("k" + i, "v" + i);
        }
        assertEquals(8, t.capacity());      // 6 / 8 = 0.75 - ещё не больше 0.75
        t.put("k6", "v6");                  // 7 / 8 > 0.75 -> расширение
        assertEquals(16, t.capacity());
        for (int i = 7; i < 200; i++) {
            t.put("k" + i, "v" + i);
        }
        assertEquals(200, t.size());
        assertTrue(t.capacity() >= 256);
        for (int i = 0; i < 200; i++) {
            assertEquals("v" + i, t.get("k" + i));
        }
    }

    @Test
    void nullArgumentsRejected() {
        StringHashTable t = new StringHashTable();
        assertThrows(IllegalArgumentException.class, () -> t.put(null, "v"));
        assertThrows(IllegalArgumentException.class, () -> t.put("k", null));
        assertThrows(IllegalArgumentException.class, () -> t.get(null));
        assertThrows(IllegalArgumentException.class, () -> t.remove(null));
    }

    @Test
    void negativeHashStillGivesValidIndex() {
        StringHashTable t = new StringHashTable();
        String key = "zzzzzzzzzzzzzzzzzzzz";      // длинная строка -> переполнение int, хеш может быть отрицательным
        t.put(key, "ok");
        assertEquals("ok", t.get(key));
    }
}
