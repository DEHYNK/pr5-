package com.sukanets.fsm;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class SimpleAutomatonTest {
    private final WordAutomaton automaton = new SimpleAutomaton();

    @ParameterizedTest
    @CsvSource({"abcTESTabc, F", "abcTES, 3", "TE, 2", "qwerty, 0"})
    void worksOnSimpleStrings(String input, String expected) {
        assertEquals(expected, automaton.result(input));
    }

    // показує помилку першої версії: слово є, але F не досягається
    @ParameterizedTest
    @ValueSource(strings = {"TTEST", "TETEST", "aTTEST"})
    void missesWordAfterExtraT(String input) {
        assertNotEquals("F", automaton.result(input));
    }
}
