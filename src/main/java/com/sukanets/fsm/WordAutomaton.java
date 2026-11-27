package com.sukanets.fsm;

public abstract class WordAutomaton {

    // один крок: поточний стан + символ -> новий стан
    protected abstract State step(State current, char symbol);

    public State run(String input) {
        State state = State.S0;
        for (int i = 0; i < input.length(); i++) {
            state = step(state, input.charAt(i));
            if (state == State.F) {
                break; // далі читати немає сенсу, слово вже знайдено
            }
        }
        return state;
    }

    public String result(String input) {
        return run(input).label();
    }
}
