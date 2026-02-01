package ru.yandex.practicum;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class WordleDictionary {
    public static final int WORD_LENGTH = 5;

    private final List<String> words;
    private final Random random = new Random();

    public WordleDictionary(List<String> words) {
        this.words = new ArrayList<>(words);
        Collections.sort(this.words);
    }

    public static String normalize(String word) {
        if (word == null) {
            return "";
        }
        return word.toLowerCase().replace('ё', 'е').trim();
    }

    public static boolean isValidWord(String word) {
        if (word == null || word.length() != WORD_LENGTH) {
            return false;
        }
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c < 'а' || c > 'я') {
                return false;
            }
        }
        return true;
    }

    public boolean contains(String word) {
        if (word == null) {
            return false;
        }
        String normalized = normalize(word);
        return Collections.binarySearch(words, normalized) >= 0;
    }

    public String getRandomWord() {
        if (words.isEmpty()) {
            return null;
        }
        return words.get(random.nextInt(words.size()));
    }

    public List<String> getWords() {
        return Collections.unmodifiableList(words);
    }

    public static String makeHint(String guess, String answer) {
        char[] hint = new char[WORD_LENGTH];
        char[] answerLetters = answer.toCharArray();

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                hint[i] = '+';
                answerLetters[i] = 0;
            } else {
                hint[i] = '-';
            }
        }

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (hint[i] == '+') {
                continue;
            }
            for (int j = 0; j < WORD_LENGTH; j++) {
                if (guess.charAt(i) == answerLetters[j]) {
                    hint[i] = '^';
                    answerLetters[j] = 0;
                    break;
                }
            }
        }

        return new String(hint);
    }
}
