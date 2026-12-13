package task01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class Task01Test {
    @Test
    void sumExamples() {
        assertEquals(0, RecursiveSum.sum(0));
        assertEquals(1, RecursiveSum.sum(1));
        assertEquals(10, RecursiveSum.sum(4));
        assertEquals(5050, RecursiveSum.sum(100));
    }

    @Test
    void sumNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> RecursiveSum.sum(-1));
    }

    @Test
    void sequenceExamples() {
        assertEquals(2, RecurrentSequence.s(0));
        assertEquals(3, RecurrentSequence.s(1));
        assertEquals(7, RecurrentSequence.s(2));
        assertEquals(13, RecurrentSequence.s(3));
        // замкнутая формула s(n) = (5 * 2^n + (-1)^n) / 3
        assertEquals((5 * 1024 + 1) / 3, RecurrentSequence.s(10));
    }

    @Test
    void sequenceNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> RecurrentSequence.s(-5));
    }

    @Test
    void bracketsForThree() {
        assertEquals(List.of("((()))", "(()())", "(())()", "()(())", "()()()"),
                BracketGenerator.generateAll(3));
    }

    @Test
    void bracketsCountsAreCatalanNumbers() {
        assertEquals(List.of(""), BracketGenerator.generateAll(0));
        assertEquals(1, BracketGenerator.generateAll(1).size());
        assertEquals(2, BracketGenerator.generateAll(2).size());
        assertEquals(14, BracketGenerator.generateAll(4).size());
        assertEquals(42, BracketGenerator.generateAll(5).size());
    }
}
