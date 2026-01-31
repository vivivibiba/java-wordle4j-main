package ru.yandex.practicum;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.HashSet;

public class WordleDictionary {

    private final List<String> words;
    private final Set<String> wordSet;
    private final Random random = new Random();

    public WordleDictionary(List<String> words) {
        this.words = new ArrayList<>(words);
        this.wordSet = new HashSet<>(words);
    }

    public int size() {
        return words.size();
    }

    public boolean contains(String word) {
        return wordSet.contains(word);
    }

    public String getRandomWord() {
        if (words.isEmpty()) {
            throw new IllegalStateException("Словарь пуст.");
        }
        return words.get(random.nextInt(words.size()));
    }

    public List<String> getWords() {
        return Collections.unmodifiableList(words);
    }

    public static String normalize(String raw) {
        if (raw == null) {
            return "";
        }
        return raw.trim()
                .toLowerCase()
                .replace('ё', 'е');
    }

    public static boolean isValidWord(String word) {
        if (word == null || word.length() != 5) {
            return false;
        }
        for (int i = 0; i < 5; i++) {
            char c = word.charAt(i);
            if (c < 'а' || c > 'я') {
                return false;
            }
        }
        return true;
    }

    public static String makeHint(String guess, String answer) {
        guess = normalize(guess);
        answer = normalize(answer);

        char[] result = new char[5];
        for (int i = 0; i < 5; i++) {
            result[i] = '-';
        }

        boolean[] usedAnswer = new boolean[5];
        boolean[] usedGuess = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                result[i] = '+';
                usedAnswer[i] = true;
                usedGuess[i] = true;
            }
        }

        for (int i = 0; i < 5; i++) {
            if (usedGuess[i]) {
                continue;
            }
            char c = guess.charAt(i);
            for (int j = 0; j < 5; j++) {
                if (!usedAnswer[j] && c == answer.charAt(j)) {
                    result[i] = '^';
                    usedAnswer[j] = true;
                    break;
                }
            }
        }

        return new String(result);
    }
}
