package com.aluraChallenges.bukap.utils;

public class Printer {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String asciiBook =
            ANSI_BLUE +
                    "      __...--~~~~~-._   _.-~~~~~--...__\n" +
                    "    //               `V'               \\\\ \n" +
                    "   //                 |                 \\\\ \n" +
                    "  //__...--~~~~~~-._  |  _.-~~~~~~--...__\\\\ \n" +
                    " //__.....----~~~~._\\ | /_.~~~~----.....__\\\\\n" +
                    "====================\\\\|//====================\n" +
                    "          B U K A P  ·  G U T E N D E X         " +
                    ANSI_RESET;


    public void printMenu() {
        System.out.println(asciiBook);
        printOptions();
    }

    public void printOptions() {
        System.out.println(ANSI_BLUE + "=============================================" + ANSI_RESET);

        System.out.println(ANSI_YELLOW + " 0. Salir" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 1. Buscar libros por título" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 2. Top 10: libros más descargados" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 3. Estadísticas de descargas" + ANSI_RESET);


        System.out.println(ANSI_BLUE + "==============================================" + ANSI_RESET);
    }

    public void printLanguageMenu() {
        System.out.println(ANSI_BLUE + "============================================" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "        Selección de idioma de libros" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "============================================" + ANSI_RESET);

        System.out.println(ANSI_YELLOW + " 1. Español (es)" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 2. Inglés (en)" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 3. Francés (fr)" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 4. Alemán (de)" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 5. Italiano (it)" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 6. Portugués (pt)" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 7. Español + Inglés (es,en)" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + " 0. TODOS los idiomas" + ANSI_RESET);

        System.out.println(ANSI_BLUE + "============================================" + ANSI_RESET);
    }
}
