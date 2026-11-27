package com.sukanets.fsm;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        WordAutomaton simple = new SimpleAutomaton();
        WordAutomaton fixed = new FixedAutomaton();

        System.out.println("Приклади з завдання:");
        for (String s : new String[]{"abcTESTabc", "abcTES", "TEST", "xyz", "aTEbTES"}) {
            System.out.println("\"" + s + "\" -> " + fixed.result(s));
        }

        System.out.println();
        System.out.println("Рядки де перша версія не знаходила слово:");
        for (String s : new String[]{"TTEST", "TETEST", "aTTESTb"}) {
            System.out.println("\"" + s + "\" було " + simple.result(s) + ", стало " + fixed.result(s));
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
