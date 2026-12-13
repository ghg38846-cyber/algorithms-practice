package task07;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PalindromeCheckerTest {
    @Test
    void palindromes() {
        assertTrue(PalindromeChecker.isPalindrome(""));
        assertTrue(PalindromeChecker.isPalindrome("   "));
        assertTrue(PalindromeChecker.isPalindrome("a"));
        assertTrue(PalindromeChecker.isPalindrome("abba"));
        assertTrue(PalindromeChecker.isPalindrome("Aba Cab a"));
        assertTrue(PalindromeChecker.isPalindrome("А роза упала на лапу Азора"));
        assertTrue(PalindromeChecker.isPalindrome("Never odd or even"));
    }

    @Test
    void notPalindromes() {
        assertFalse(PalindromeChecker.isPalindrome("ab"));
        assertFalse(PalindromeChecker.isPalindrome("abca"));
        assertFalse(PalindromeChecker.isPalindrome("hello world"));
    }

    @Test
    void longLineForcesDequeGrowth() {
        String half = "abcdefghij".repeat(50);
        String reversed = new StringBuilder(half).reverse().toString();
        assertTrue(PalindromeChecker.isPalindrome(half + reversed));
        assertFalse(PalindromeChecker.isPalindrome(half + "x" + half));
    }
}
