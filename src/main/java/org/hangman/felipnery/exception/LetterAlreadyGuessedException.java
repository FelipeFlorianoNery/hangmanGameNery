package org.hangman.felipnery.exception;


public class LetterAlreadyGuessedException extends Exception {
    public LetterAlreadyGuessedException(String message) {
        super(message);
    }
}