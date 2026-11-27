package com.sukanets.fsm;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        WordAutomaton simple = new SimpleAutomaton();
        WordAutomaton fixed = new FixedAutomaton();

        String[] examples = {"abcTESTabc", "abcTES", "TEST", "xyz", "TTEST", "TETEST", "TESTEST", "aTEbTES"};
        System.out.println("рядок          проста  виправлена");
        for (String s : examples) {
            System.out.printf("%-14s %-7s %s%n", s, simple.result(s), fixed.result(s));
        }

        System.out.println();
        System.out.println("Введіть свій рядок, порожній рядок для виходу");
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.isEmpty()) {
                break;
            }
            System.out.println("\"" + line + "\" -> " + fixed.result(line));
        }
    }
}
