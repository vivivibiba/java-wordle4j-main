package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void load_readsFileAndFiltersWords() throws Exception {
        Path file = tempDir.resolve("dict.txt");

        // Добавляем слова разного вида,  чтобы проверить фильтрацию и нормализацию
        List<String> lines = List.of(
                "ГЕРОЙ",
                "ЁЖИКИ",
                "кот",
                "abcde",
                "пятььь",
                "тест"
        );
        Files.write(file, lines, StandardCharsets.UTF_8);

        PrintWriter log = new PrintWriter(new StringWriter());
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log);

        WordleDictionary dictionary = loader.load(file.toString());

        // В словаре должны остаться только пятибуквенные русские слова
        // Слова должны быть нормализованы
        assertTrue(dictionary.contains("герой"));
        assertTrue(dictionary.contains("ежики"));
        assertFalse(dictionary.contains("кот"));
        assertFalse(dictionary.contains("abcde"));
    }

    @Test
    void load_whenFileIsMissing_throwsIOException() {
        Path missing = tempDir.resolve("missing.txt");

        PrintWriter log = new PrintWriter(new StringWriter());
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log);

        // Проверяем что при отсутствии файла появляется ошибка ввода вывода
        assertThrows(IOException.class, () -> loader.load(missing.toString()));
    }

    @Test
    void load_whenFileIsEmpty_throwsDictionaryIsEmptyException() throws Exception {
        Path empty = tempDir.resolve("empty.txt");
        Files.write(empty, List.of(), StandardCharsets.UTF_8);

        PrintWriter log = new PrintWriter(new StringWriter());
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log);

        // Проверяем что пустой словарь считается ошибкой
        assertThrows(DictionaryIsEmptyException.class, () -> loader.load(empty.toString()));
    }
}
