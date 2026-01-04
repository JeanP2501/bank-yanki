package com.bank.yanki.exception;

/**
 * Excepción lanzada cuando se intenta crear un monedero que ya existe.
 */
public class WalletAlreadyExistsException extends RuntimeException {

    public WalletAlreadyExistsException(String message) {
        super(message);
    }
}
