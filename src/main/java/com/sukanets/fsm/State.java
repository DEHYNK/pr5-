package com.sukanets.fsm;

// стани автомата: S0 нічого не знайдено, S1 "T", S2 "TE", S3 "TES", F знайдено "TEST"
public enum State {
    S0("0"), S1("1"), S2("2"), S3("3"), F("F");

    private final String label;

    State(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
