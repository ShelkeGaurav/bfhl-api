package com.bfhl.exception;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<ErrorResponse>
    handleValidationException(
            MethodArgumentNotValidException ex
    ) {

        Map<String, String> errors =
                new HashMap<>();

        for (FieldError error :
                ex.getBindingResult()
                        .getFieldErrors()) {

            errors.put(
                    error.getField(),
                    error.getDefaultMessage()
            );
        }

        log.warn(
                "Validation error {}",
                errors
        );

        return ResponseEntity
                .badRequest()
                .body(
                        ErrorResponse.builder()
                                .isSuccess(false)
                                .errorCode(
                                        "VALIDATION_ERROR"
                                )
                                .message(
                                        "Validation failed"
                                )
                                .validationErrors(
                                        errors
                                )
                                .timestamp(
                                        LocalDateTime.now()
                                )
                                .build()
                );
    }

    @ExceptionHandler(
            MissingRequestHeaderException.class
    )
    public ResponseEntity<ErrorResponse>
    handleMissingHeader(
            MissingRequestHeaderException ex
    ) {

        log.warn(
                "Missing header {}",
                ex.getHeaderName()
        );

        return ResponseEntity
                .badRequest()
                .body(
                        ErrorResponse.builder()
                                .isSuccess(false)
                                .errorCode(
                                        "MISSING_HEADER"
                                )
                                .message(
                                        ex.getMessage()
                                )
                                .timestamp(
                                        LocalDateTime.now()
                                )
                                .build()
                );
    }

    @ExceptionHandler(
            InvalidRequestException.class
    )
    public ResponseEntity<ErrorResponse>
    handleBusinessException(
            InvalidRequestException ex
    ) {

        log.warn(
                "Business validation error {}",
                ex.getMessage()
        );

        return ResponseEntity
                .badRequest()
                .body(
                        ErrorResponse.builder()
                                .isSuccess(false)
                                .errorCode(
                                        "INVALID_REQUEST"
                                )
                                .message(
                                        ex.getMessage()
                                )
                                .timestamp(
                                        LocalDateTime.now()
                                )
                                .build()
                );
    }

    @ExceptionHandler(
            ConstraintViolationException.class
    )
    public ResponseEntity<ErrorResponse>
    handleConstraintViolation(
            ConstraintViolationException ex
    ) {

        log.warn(
                "Constraint violation {}",
                ex.getMessage()
        );

        return ResponseEntity
                .badRequest()
                .body(
                        ErrorResponse.builder()
                                .isSuccess(false)
                                .errorCode(
                                        "CONSTRAINT_VIOLATION"
                                )
                                .message(
                                        ex.getMessage()
                                )
                                .timestamp(
                                        LocalDateTime.now()
                                )
                                .build()
                );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse>
    handleGenericException(
            Exception ex
    ) {

        log.error(
                "Unexpected exception",
                ex
        );

        return ResponseEntity
                .status(
                        HttpStatus.INTERNAL_SERVER_ERROR
                )
                .body(
                        ErrorResponse.builder()
                                .isSuccess(false)
                                .errorCode(
                                        "INTERNAL_SERVER_ERROR"
                                )
                                .message(
                                        "Unexpected server error"
                                )
                                .timestamp(
                                        LocalDateTime.now()
                                )
                                .build()
                );
    }
}