package ru.yandex.practicum;

public class DictionaryIsEmptyException extends DictionaryLoadException {
    public DictionaryIsEmptyException(String message) {
        super(message);
    }
}
