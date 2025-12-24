package com.hackerrank.productcatalog.exception;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;

@Slf4j
@Getter
public abstract class BusinessException extends RuntimeException {
    private final String errorCode;
    private final @NonNull HttpStatus httpStatus;

    protected BusinessException(String message, String errorCode, @NonNull HttpStatus httpStatus) {
        super(message);
        this.errorCode = errorCode;
        this.httpStatus = httpStatus;
    }
}