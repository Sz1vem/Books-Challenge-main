package com.aluraChallenges.bukap.main;


import com.aluraChallenges.bukap.dto.BookDTO;
import com.aluraChallenges.bukap.dto.GutendexResponseDTO;
import com.aluraChallenges.bukap.features.DataManager;
import com.aluraChallenges.bukap.mappers.BookMapper;
import com.aluraChallenges.bukap.services.DataTransformer;
import com.aluraChallenges.bukap.services.FetchApi;
import com.aluraChallenges.bukap.services.LanguageSelector;
import com.aluraChallenges.bukap.services.StatisticsService;
import com.aluraChallenges.bukap.utils.Printer;
import com.aluraChallenges.bukap.utils.UrlUtils;

import java.util.IntSummaryStatistics;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";

    public static final String BASE_URL = "https://gutendex.com/books/";

    private final Scanner keyboard = new Scanner(System.in);
    private final Printer printer = new Printer();
    private final LanguageSelector languageSelector = new LanguageSelector();
    private final DataTransformer dataTransformer = new DataTransformer();
    private final FetchApi fetcher = new FetchApi();


    public void showMenu() {
        boolean running = true;

        DataManager manager = new DataManager(dataTransformer, fetcher);
        StatisticsService statisticsService = new StatisticsService();

        while (running) {
            printer.printMenu();

            System.out.print(ANSI_GREEN + "Ingrese la opción deseada: " + ANSI_RESET);
            String input = keyboard.nextLine();

            switch (input) {
                case "0":
                    System.out.println(ANSI_RED + "\nSaliendo de BUKAP. ¡Hasta luego!" + ANSI_RESET);
                    running = false;
                    break;
                case "1": {
                    System.out.println(ANSI_YELLOW + "\n[Opción 1] Buscar libros por título..." + ANSI_RESET);
                    System.out.print(ANSI_GREEN + "Ingrese el nombre del libro que buscas: " + ANSI_RESET);
                    String searchValue = keyboard.nextLine();
                    String languageSelected = languageSelector.selectLanguage();
                    String satinizedLanguage = languageSelected == null ? "" : languageSelected;
                    String nextUrl = BASE_URL + satinizedLanguage;
                    while (true) {
                        var res = manager.searchByTitle(searchValue, nextUrl);
                        Optional<BookDTO> searchResult = res.results().stream()
                                .filter(b -> b.title().toUpperCase().contains(searchValue.toUpperCase()))
                                .findFirst();
                        if (searchResult.isPresent()) {
                            System.out.println(BookMapper.toBook(searchResult.get()));
                            break;
                        } else {
                            System.out.println(ANSI_RED + "Libro no encontrado!!!" + ANSI_RESET);
                            if (res.next() == null) {
                                System.out.println("\nNo hay más resultados.");
                                break;
                            }
                            if (UrlUtils.extractPage(res.next()).isPresent()) {
                                System.out.print(ANSI_GREEN + "\n¿Continuar buscando en la página " + UrlUtils.extractPage(res.next()).get() + "? (s/n): " + ANSI_RESET);
                            }

                            String choice = keyboard.nextLine();

                            if (!choice.equalsIgnoreCase("s")) {
                                break;
                            }
                            nextUrl = res.next();

                        }
                    }

                    break;
                }
                case "2": {
                    System.out.println(ANSI_YELLOW + "\n[Opción 2] Top 10 libros más descargados..." + ANSI_RESET);
                    String languageSelected = languageSelector.selectLanguage();
                    String satinizedLanguage = languageSelected == null ? "" : languageSelected;
                    String finalUrl = BASE_URL + satinizedLanguage;
                    manager.top10(finalUrl);
                    break;
                }
                case "3": {
                    System.out.println(ANSI_YELLOW + "\n[Opción 3] Estadísticas de descargas..." + ANSI_RESET);

                    String languageSelected = languageSelector.selectLanguage();
                    String satinizedLanguage = languageSelected == null ? "" : languageSelected;
                    String finalUrl = BASE_URL + satinizedLanguage;

                    GutendexResponseDTO res = manager.apiResponse(finalUrl);


                    IntSummaryStatistics stats = statisticsService.calculateDownloadStats(res.results());

                    System.out.println(ANSI_BLUE + "\n📊 Estadísticas de descargas\n" + ANSI_RESET);
                    System.out.println(ANSI_GREEN + "Libros analizados: " + ANSI_RESET + stats.getCount());
                    System.out.println(ANSI_GREEN + "Promedio de descargas: " + ANSI_RESET + Math.round(stats.getAverage()));
                    System.out.println(ANSI_GREEN + "Máximo de descargas: " + ANSI_RESET + stats.getMax());
                    System.out.println(ANSI_GREEN + "Mínimo de descargas: " + ANSI_RESET + stats.getMin());

                    break;
                }

                default:
                    System.out.println(ANSI_RED + "\nOpción no válida. Por favor intente de nuevo." + ANSI_RESET);
            }

            System.out.println(ANSI_BLUE + "\nPresione ENTER para continuar..." + ANSI_RESET);
            keyboard.nextLine();
        }

        keyboard.close();
    }


}
