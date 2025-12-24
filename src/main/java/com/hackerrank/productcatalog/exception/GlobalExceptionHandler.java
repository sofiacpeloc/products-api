package com.hackerrank.productcatalog.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.hackerrank.productcatalog.dto.ErrorDTO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleBusinessException(
            ProductNotFoundException ex,
            HttpServletRequest request) {
        log.error("Product not found: {} at {}", ex.getMessage(), request.getRequestURI());
        return createErrorResponse(ex.getHttpStatus(), ex.getMessage(), request);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDTO> handleTypeMismatch(MethodArgumentTypeMismatchException ex,
            HttpServletRequest request) {
        log.error("Invalid type for parameter: {} at {}", ex.getMessage(), request.getRequestURI());
        return createErrorResponse(HttpStatus.BAD_REQUEST, "Invalid type", request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleException(Exception ex, HttpServletRequest request) {
        log.error("Internal server error at {}", request.getRequestURI());
        return createErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error", request);
    }

    private ResponseEntity<ErrorDTO> createErrorResponse(HttpStatus status, String detail, HttpServletRequest request) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setType("/errors/" + status.name().toLowerCase().replace('_', '-'));
        errorDTO.setTitle(status.getReasonPhrase());
        errorDTO.setStatus(status.value());
        errorDTO.setDetail(detail);
        errorDTO.setInstance(request.getRequestURI());
        errorDTO.setTimestamp(Instant.now());
        return new ResponseEntity<>(errorDTO, status);
    }

}
