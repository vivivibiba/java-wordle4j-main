package ru.yandex.practicum;

import java.io.PrintWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Wordle {

    private static final String DICTIONARY_FILE = "words_ru.txt";
    private static final String LOG_FILE = "log.txt";

    public static void main(String[] args) {
        try (PrintWriter log = createLogWriter()) {
            runGame(log);
        } catch (Exception e) {
            // Если даже лог не удалось создать, просто покажем сообщение
            System.out.println("Произошла ошибка. Игра завершена.");
        }
    }

    private static PrintWriter createLogWriter() throws IOException {
        return new PrintWriter(Files.newBufferedWriter(Path.of(LOG_FILE), StandardCharsets.UTF_8));
    }

    private static void runGame(PrintWriter log) {
        try {
            WordleDictionaryLoader loader = new WordleDictionaryLoader(log);
            WordleDictionary dictionary = loader.load(DICTIONARY_FILE);

            WordleGame game = new WordleGame(dictionary, log);

            try (Scanner scanner = new Scanner(System.in)) {
                playLoop(scanner, game);
            }

            System.out.println("Загаданное слово: " + game.getAnswer());
        } catch (Exception e) {
            log.println("Ошибка программы: " + e.getMessage());
            e.printStackTrace(log);
            System.out.println("Произошла ошибка. Подробности в log.txt");
        }
    }

    private static void playLoop(Scanner scanner, WordleGame game) {
        while (!game.isFinished()) {
            System.out.print("Введите слово (Enter для подсказки): ");
            String input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                String hintWord = game.getHintWord();
                System.out.println(hintWord);
                input = hintWord;
            }

            try {
                String hint = game.makeMove(input);
                System.out.println(hint);

                if (game.isWin()) {
                    System.out.println("Вы угадали!");
                } else if (!game.isFinished()) {
                    System.out.println("Осталось попыток: " + game.getStepsLeft());
                }
            } catch (WordleGameException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
