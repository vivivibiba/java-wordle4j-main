package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleGameTest {

    @Test
    void makeMove_whenGuessIsRight_setsWinAndFinishes() throws Exception {
        WordleDictionary dictionary = new WordleDictionary(List.of("набой"));
        WordleGame game = new WordleGame(dictionary, new PrintWriter(new StringWriter()));

        // Проверяем что точное совпадение даёт пять плюсов
        String hint = game.makeMove("набой");
        assertEquals("+++++", hint);

        // Проверяем что игра завершилась победой
        assertTrue(game.isWin());
        assertTrue(game.isFinished());
        assertEquals(5, game.getStepsLeft());
    }

    @Test
    void makeMove_whenWordHasWrongFormat_throwsInvalidWordFormatException() {
        WordleDictionary dictionary = new WordleDictionary(List.of("набой"));
        WordleGame game = new WordleGame(dictionary, new PrintWriter(new StringWriter()));

        // Проверяем что пустая строка не проходит проверку формата
        assertThrows(InvalidWordFormatException.class, () -> game.makeMove(""));

        // Проверяем что слово из английских букв не проходит проверку формата
        assertThrows(InvalidWordFormatException.class, () -> game.makeMove("abcde"));
    }

    @Test
    void makeMove_whenWordIsNotInDictionary_throwsWordNotFoundInDictionaryException() {
        WordleDictionary dictionary = new WordleDictionary(List.of("набой"));
        WordleGame game = new WordleGame(dictionary, new PrintWriter(new StringWriter()));

        // Проверяем что неизвестное словарю слово вызывает отдельную ошибку
        assertThrows(WordNotFoundInDictionaryException.class, () -> game.makeMove("герой"));
    }

    @Test
    void makeMove_whenGuessIsWrong_decreasesSteps() throws Exception {
        WordleDictionary dictionary = new WordleDictionary(List.of("набой", "герой"));
        WordleGame game = new WordleGame(dictionary, new PrintWriter(new StringWriter()));

        String answer = game.getAnswer();

        // Выбираем другое слово которое точно есть в словаре и не равно ответу
        String other = answer.equals("набой") ? "герой" : "набой";

        int before = game.getStepsLeft();
        String hint = game.makeMove(other);

        // Проверяем что подсказка имеет длину пять
        assertEquals(5, hint.length());

        // Проверяем что попыток стало меньше
        assertEquals(before - 1, game.getStepsLeft());
        assertFalse(game.isWin());
    }

    @Test
    void getHintWord_returnsDifferentWordsWhenPossible() {
        WordleDictionary dictionary = new WordleDictionary(List.of("набой", "герой", "абрик"));
        WordleGame game = new WordleGame(dictionary, new PrintWriter(new StringWriter()));

        // Проверяем что подсказка берётся из словаря
        String first = game.getHintWord();
        assertTrue(dictionary.contains(first));

        // Проверяем что следующая подсказка не повторяет предыдущую
        String second = game.getHintWord();
        assertTrue(dictionary.contains(second));
        assertNotEquals(first, second);
    }
}
