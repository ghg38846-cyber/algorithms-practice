package task07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LinkedBracketStackTest {
    @Test
    void newStackIsEmpty() {
        LinkedBracketStack s = new LinkedBracketStack();
        assertTrue(s.isEmpty());
        assertEquals(0, s.size());
    }

    @Test
    void emptyPopAndTopThrow() {
        LinkedBracketStack s = new LinkedBracketStack();
        assertThrows(IllegalStateException.class, s::pop);
        assertThrows(IllegalStateException.class, s::top);
    }

    @Test
    void lifoOrder() {
        LinkedBracketStack s = new LinkedBracketStack();
        s.push('(');
        s.push('[');
        s.push('{');
        assertEquals(3, s.size());
        assertEquals('{', s.top());
        assertEquals(3, s.size());           // top не удаляет
        assertEquals('{', s.pop());
        assertEquals('[', s.pop());
        assertEquals('(', s.pop());
        assertTrue(s.isEmpty());
        assertThrows(IllegalStateException.class, s::pop);
    }

    @Test
    void allSixBracketsAccepted() {
        LinkedBracketStack s = new LinkedBracketStack();
        for (char c : "()[]{}".toCharArray()) {
            s.push(c);
        }
        assertEquals(6, s.size());
        assertEquals('}', s.pop());
    }

    @Test
    void invalidCharacterRejectedAndStackUnchanged() {
        LinkedBracketStack s = new LinkedBracketStack();
        s.push('(');
        assertThrows(IllegalArgumentException.class, () -> s.push('a'));
        assertThrows(IllegalArgumentException.class, () -> s.push(' '));
        assertEquals(1, s.size());
        assertFalse(s.isEmpty());
        assertEquals('(', s.top());
    }

    @Test
    void reuseAfterEmptying() {
        LinkedBracketStack s = new LinkedBracketStack();
        s.push('(');
        s.pop();
        s.push(')');
        assertEquals(')', s.top());
        assertEquals(1, s.size());
    }
}
