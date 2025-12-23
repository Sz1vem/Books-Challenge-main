package com.aluraChallenges.bukap.services;

import com.aluraChallenges.bukap.utils.Printer;

import java.util.Scanner;

public class LanguageSelector {
    public String selectLanguage() {
        while (true) {
            Printer printer = new Printer();
            Scanner keyboard = new Scanner(System.in);
            printer.printLanguageMenu();
            System.out.print("Seleccione el idioma: ");
            String option = keyboard.nextLine();

            switch (option) {
                case "1":
                    return "?languages=es";
                case "2":
                    return "?languages=en";
                case "3":
                    return "?languages=fr";
                case "4":
                    return "?languages=de";
                case "5":
                    return "?languages=it";
                case "6":
                    return "?languages=pt";
                case "7":
                    return "?languages=es,en";
                case "0":
                    return null;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.\n");
            }
        }
    }
}
