package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class WordleGame {

    private static final int MAX_STEPS = 6;

    private final WordleDictionary dictionary;
    private final PrintWriter log;
    private final Random random = new Random();

    private final String answer;
    private int stepsLeft = MAX_STEPS;

    private final List<GuessInfo> history = new ArrayList<>();
    private final Set<String> usedWords = new HashSet<>();

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {
        this.dictionary = dictionary;
        this.log = log;
        this.answer = dictionary.getRandomWord();
        if (log != null) {
            log.println("Новая игра. Ответ: " + answer);
        }
    }

    public boolean isFinished() {
        return isWin() || stepsLeft <= 0;
    }

    public boolean isWin() {
        if (history.isEmpty()) {
            return false;
        }
        GuessInfo last = history.get(history.size() - 1);
        return last.guess.equals(answer);
    }

    public int getStepsLeft() {
        return stepsLeft;
    }

    public String getAnswer() {
        return answer;
    }

    public String makeMove(String rawGuess) throws WordleGameException {
        String guess = WordleDictionary.normalize(rawGuess);

        if (!WordleDictionary.isValidWord(guess)) {
            throw new InvalidWordFormatException("Введите слово из 5 русских букв.");
        }

        if (!dictionary.contains(guess)) {
            throw new WordNotFoundInDictionaryException("Слова нет в словаре.");
        }

        String hint = WordleDictionary.makeHint(guess, answer);

        history.add(new GuessInfo(guess, hint));
        usedWords.add(guess);
        stepsLeft--;

        if (log != null) {
            log.println("Ход: " + guess + " -> " + hint + ", осталось: " + stepsLeft);
        }

        return hint;
    }

    public String getHintWord() {
        List<String> candidates = getCandidates();

        List<String> fresh = new ArrayList<>();
        for (String w : candidates) {
            if (!usedWords.contains(w)) {
                fresh.add(w);
            }
        }
        List<String> source = fresh.isEmpty() ? candidates : fresh;

        String pick = source.get(random.nextInt(source.size()));
        usedWords.add(pick);

        if (log != null) {
            log.println("Подсказка: " + pick + ", кандидатов: " + candidates.size());
        }

        return pick;
    }

    private List<String> getCandidates() {
        List<String> all = dictionary.getWords();
        List<String> result = new ArrayList<>();

        for (String candidate : all) {
            if (isCandidateOk(candidate)) {
                result.add(candidate);
            }
        }

        if (result.isEmpty()) {
            if (log != null) {
                log.println("Кандидатов нет. Это ошибка логики.");
            }
            throw new RuntimeException("Не удалось найти подходящие слова.");
        }

        return result;
    }

    private boolean isCandidateOk(String candidate) {
        for (GuessInfo info : history) {
            String expected = info.hint;
            String actual = WordleDictionary.makeHint(info.guess, candidate);
            if (!expected.equals(actual)) {
                return false;
            }
        }
        return true;
    }

    private static class GuessInfo {
        private final String guess;
        private final String hint;

        private GuessInfo(String guess, String hint) {
            this.guess = guess;
            this.hint = hint;
        }
    }
}
