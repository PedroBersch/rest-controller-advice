package io.bersch.restcontrolleradvice.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private String message;
    private final int status;
    private final String error;

    public BusinessException(String message, int status, String error) {
        this.message = message;
        this.status = status;
        this.error = error;
    }
}
