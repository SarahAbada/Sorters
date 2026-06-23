package JUnitPackage;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for {@link Sorters}.
 *
 * checkInput() accepts arrays where every character is a letter [a-zA-Z] or
 * digit [0-9], and rejects null, empty, or arrays containing anything else.
 * Both sort methods delegate to checkInput() and return null on invalid input.
 */
public class SortersTest {

    // =========================================================================
    // TC-1  checkInput — null and special-character rejection
    //
    // Verifies the two most important rejection cases:
    //   • null must return false without throwing NullPointerException.
    //   • An array containing a special character (not a letter or digit) must
    //     also return false, even when the other characters are valid.
    // =========================================================================
    @Test
    @DisplayName("TC-1: checkInput rejects null and arrays containing special characters")
    public void testCheckInput_RejectsInvalidInput() {
        assertFalse(Sorters.checkInput(null),
                "null must return false without throwing");

        assertFalse(Sorters.checkInput(new char[]{'!', '@', '#'}),
                "Pure special-character array must be rejected");

        assertFalse(Sorters.checkInput(new char[]{'a', 'b', '!'}),
                "Array with one special character among letters must be rejected");

        assertFalse(Sorters.checkInput(new char[]{' ', 'a'}),
                "Whitespace is not a letter or digit and must be rejected");
    }

    // =========================================================================
    // TC-2  checkInput — valid alphanumeric input accepted
    //
    // Every character in these arrays satisfies isLetterOrDigit(), so
    // checkInput() must return true for all of them.
    // =========================================================================
    @Test
    @DisplayName("TC-2: checkInput accepts arrays of letters and/or digits")
    public void testCheckInput_AcceptsAlphanumericInput() {
        assertTrue(Sorters.checkInput(new char[]{'a', 'b', 'c'}),
                "Lowercase letters must be accepted");

        assertTrue(Sorters.checkInput(new char[]{'A', 'B', 'C'}),
                "Uppercase letters must be accepted");

        assertTrue(Sorters.checkInput(new char[]{'1', '2', '3'}),
                "Digits must be accepted");

        assertTrue(Sorters.checkInput(new char[]{'a', 'B', '3'}),
                "Mixed letters and digits must be accepted");

        assertTrue(Sorters.checkInput(new char[]{'z'}),
                "Single valid character must be accepted");
    }

    // =========================================================================
    // TC-3  bubbleSort — correct ascending order, including case sensitivity
    //
    // Java char comparison is by Unicode value.  Uppercase letters (65-90)
    // come before lowercase letters (97-122), so 'Z' < 'a'.
    // This test verifies:
    //   • the general ascending sort is correct, and
    //   • case sensitivity is preserved (uppercase before lowercase).
    // =========================================================================
    @Test
    @DisplayName("TC-3: bubbleSort sorts alphanumeric chars in ascending (Unicode) order")
    public void testBubbleSort_AscendingOrderWithCaseSensitivity() {
        // Unicode order: '1'(49) < 'A'(65) < 'Z'(90) < 'a'(97) < 'z'(122)
        char[] input    = {'z', 'A', '1', 'a', 'Z'};
        char[] expected = {'1', 'A', 'Z', 'a', 'z'};

        char[] result = Sorters.bubbleSort(input);

        assertNotNull(result, "bubbleSort must not return null for valid input");
        assertArrayEquals(expected, result,
                "bubbleSort must sort by ascending Unicode value");
    }

    // =========================================================================
    // TC-4  reverseSort — correct descending order and null for invalid input
    //
    // Checks two things in one focused test:
    //   • valid alphanumeric input is sorted in strictly descending order, and
    //   • a null argument returns null without throwing.
    // =========================================================================
    @Test
    @DisplayName("TC-4: reverseSort sorts valid input descending and returns null for null input")
    public void testReverseSort_DescendingOrderAndNullGuard() {
        // Unicode descending: 'z'(122) > 'a'(97) > 'Z'(90) > 'A'(65) > '0'(48)
        char[] input    = {'A', 'z', '0', 'Z', 'a'};
        char[] expected = {'z', 'a', 'Z', 'A', '0'};

        char[] result = Sorters.reverseSort(input);

        assertNotNull(result, "reverseSort must not return null for valid input");
        assertArrayEquals(expected, result,
                "reverseSort must sort by descending Unicode value");

        assertNull(Sorters.reverseSort(null),
                "reverseSort(null) must return null without throwing");
    }

    // =========================================================================
    // TC-5  bubbleSort vs reverseSort — outputs are exact inverses
    //
    // For any valid array of distinct characters, the ascending result of
    // bubbleSort and the descending result of reverseSort must mirror each
    // other perfectly.  Two copies of the input are required because both
    // methods sort in-place, mutating the array they receive.
    // =========================================================================
    @Test
    @DisplayName("TC-5: bubbleSort and reverseSort produce exactly inverse orderings")
    public void testSortMethods_ProduceInverseOrderings() {
        char[] forBubble  = {'d', 'b', 'G', '5', 'a', 'Z', '9'};
        char[] forReverse = {'d', 'b', 'G', '5', 'a', 'Z', '9'};

        char[] ascending  = Sorters.bubbleSort(forBubble);
        char[] descending = Sorters.reverseSort(forReverse);

        assertNotNull(ascending,  "bubbleSort must not return null for valid input");
        assertNotNull(descending, "reverseSort must not return null for valid input");
        assertEquals(ascending.length, descending.length,
                "Both results must have the same length");

        int n = ascending.length;
        for (int i = 0; i < n; i++) {
            assertEquals(ascending[i], descending[n - 1 - i],
                    String.format(
                            "ascending[%d]='%c' should equal descending[%d]='%c'",
                            i, ascending[i], n - 1 - i, descending[n - 1 - i]));
        }
    }
}