package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryTest {

    @Test
    void normalize_makesLowercaseAndReplacesYo() {
        // Проверяем что слово становится в нижнем регистре
        // Проверяем что "ё" заменяется на "е"
        assertEquals("ежики", WordleDictionary.normalize("ЁЖИКИ"));
    }

    @Test
    void isValidWord_checksLengthAndRussianLetters() {
        // Проверяем что пять русских букв считаются корректным словом
        assertTrue(WordleDictionary.isValidWord("герой"));

        // Проверяем что слово другой длины не подходит
        assertFalse(WordleDictionary.isValidWord("кот"));

        // Проверяем что английские буквы не подходят
        assertFalse(WordleDictionary.isValidWord("abcde"));
    }

    @Test
    void contains_usesNormalization() {
        WordleDictionary dictionary = new WordleDictionary(List.of("ежики", "герой"));

        // Проверяем что поиск работает даже если ввод в верхнем регистре и с "ё"
        assertTrue(dictionary.contains("ЁЖИКИ"));
    }

    @Test
    void constructor_sortsWords() {
        WordleDictionary dictionary = new WordleDictionary(List.of("герой", "абрик"));

        // Проверяем что слова отсортированы по алфавиту
        assertEquals(List.of("абрик", "герой"), dictionary.getWords());
    }
}
