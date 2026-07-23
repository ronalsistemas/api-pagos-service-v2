package com.rcasani.error;

import lombok.Getter;

@Getter
public class CobroErrorException extends RuntimeException {

    private final int httpStatusCode;
    private final String status;

    public CobroErrorException(String message, String status, int httpStatusCode) {
        super(message);
        this.status = status;
        this.httpStatusCode = httpStatusCode;
    }
}