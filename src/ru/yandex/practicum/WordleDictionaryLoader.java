package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class WordleDictionaryLoader {

    private final PrintWriter log;

    public WordleDictionaryLoader(PrintWriter log) {
        this.log = log;
    }

    public WordleDictionary load(String filename) throws IOException, DictionaryLoadException {
        Set<String> unique = new LinkedHashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String word = WordleDictionary.normalize(line);
                if (word.isEmpty()) {
                    continue;
                }
                if (WordleDictionary.isValidWord(word)) {
                    unique.add(word);
                }
            }
        } catch (IOException e) {
            if (log != null) {
                log.println("Не удалось прочитать словарь: " + filename);
                e.printStackTrace(log);
            }
            throw e;
        }

        if (unique.isEmpty()) {
            throw new DictionaryIsEmptyException("Словарь пуст или в нём нет слов из 5 букв.");
        }

        List<String> words = new ArrayList<>(unique);
        return new WordleDictionary(words);
    }
}
