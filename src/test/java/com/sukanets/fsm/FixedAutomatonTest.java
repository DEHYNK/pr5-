package com.sukanets.fsm;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FixedAutomatonTest {
    private final WordAutomaton automaton = new FixedAutomaton();

    static Stream<Arguments> basicCases() {
        return Stream.of(
                Arguments.of("abcTESTabc", "F"),
                Arguments.of("TEST", "F"),
                Arguments.of("TESTTEST", "F"),
                Arguments.of("abcTES", "3"),
                Arguments.of("xxTE", "2"),
                Arguments.of("T", "1"),
                Arguments.of("", "0"),
                Arguments.of("hello", "0"),
                Arguments.of("test", "0"),
                Arguments.of("TES T", "1"),
                Arguments.of("TESt", "0"));
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @MethodSource("basicCases")
    void basic(String input, String expected) {
        assertEquals(expected, automaton.result(input));
    }

    // рядки, на яких ламалась перша версія
    @ParameterizedTest(name = "fix: \"{0}\" -> {1}")
    @CsvSource({"TTEST, F", "TETEST, F", "TESTEST, F", "TETTEST, F", "aTTTEST, F", "TET, 1", "TEST, F"})
    void repeatedT(String input, String expected) {
        assertEquals(expected, automaton.result(input));
    }
}
