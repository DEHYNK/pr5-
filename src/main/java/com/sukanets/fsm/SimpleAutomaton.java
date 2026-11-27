package com.sukanets.fsm;

// перша версія: при будь-якій помилці автомат повертається в S0
public class SimpleAutomaton extends WordAutomaton {

    @Override
    protected State step(State current, char symbol) {
        return switch (current) {
            case S0 -> symbol == 'T' ? State.S1 : State.S0;
            case S1 -> symbol == 'E' ? State.S2 : State.S0;
            case S2 -> symbol == 'S' ? State.S3 : State.S0;
            case S3 -> symbol == 'T' ? State.F : State.S0;
            case F -> State.F;
        };
    }
}
