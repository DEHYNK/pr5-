package com.sukanets.fsm;

// виправлена версія. Проблема першої: у рядку "TTEST" друга T скидала автомат у S0,
// хоча сама вона вже є початком слова. Тепер символ T, який не підійшов, переводить у S1
public class FixedAutomaton extends WordAutomaton {

    @Override
    protected State step(State current, char symbol) {
        State expected = switch (current) {
            case S0 -> symbol == 'T' ? State.S1 : null;
            case S1 -> symbol == 'E' ? State.S2 : null;
            case S2 -> symbol == 'S' ? State.S3 : null;
            case S3 -> symbol == 'T' ? State.F : null;
            case F -> State.F;
        };
        if (expected != null) {
            return expected;
        }
        return symbol == 'T' ? State.S1 : State.S0;
    }
}
