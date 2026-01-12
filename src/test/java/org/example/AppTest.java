package org.example;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

public class AppTest {
    private static final App underTest = new App();

    @ParameterizedTest
    @ValueSource(strings = {StringUtils.EMPTY})
    @NullSource
    void compute_whenInputIsEmpty_thenReturnEmptyString(String input) {
        String result = underTest.compute(input);
        Assertions.assertEquals(StringUtils.EMPTY, result);
    }

    @Test
    void compute_whenInputHasOneCharacter_thenRunDefaultProcess() {
        String input = "a";
        String expectedResult = "a1";
        String actualResult = underTest.compute(input);
        Assertions.assertEquals(expectedResult, actualResult);
    }

    @Test
    void compute_whenInputHasUniqueCharacters_thenRunDefaultProcess() {
        String input = "asdfghjkl";
        String expectedResult = "a1s1d1f1g1h1j1k1l1";
        String actualResult = underTest.compute(input);
        Assertions.assertEquals(expectedResult, actualResult);
    }

    @Test
    void compute_whenInputHasDuplicates_thenRunDefaultProcess() {
        String input = "aaaabbbaa";
        String expectedResult = "a4b3a2";
        String actualResult = underTest.compute(input);
        Assertions.assertEquals(expectedResult, actualResult);
    }

    @Test
    void compute_whenInputHasSpecialCharacters_thenRunDefaultProcess() {
        String input = "###!!%%%%";
        String expectedResult = "#3!2%4";
        String actualResult = underTest.compute(input);
        Assertions.assertEquals(expectedResult, actualResult);
    }

    /* Output is not easily readable */
    @Test
    void compute_whenInputHasDigits_thenRunDefaultProcess() {
        String input = "111122333";
        String expectedResult = "142233";
        String actualResult = underTest.compute(input);
        Assertions.assertEquals(expectedResult, actualResult);
    }

    /* Output is not reliable. Is it 1511 of 'a's or maybe 1 'a' and 11 '5's? */
    @Test
    void compute_whenInputHasManyRepeatingCharacters_thenRunDefaultProcess() {
        String input = "aaaaaaaaaaaaaaa1bb";
        String expectedResult = "a1511b2";
        String actualResult = underTest.compute(input);
        Assertions.assertEquals(expectedResult, actualResult);
    }
}
