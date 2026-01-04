package com.bank.yanki.exception;

/**
 * Excepción lanzada cuando los datos de entrada no son válidos.
 */
public class InvalidInputException extends RuntimeException {

    public InvalidInputException(String message) {
        super(message);
    }
}
