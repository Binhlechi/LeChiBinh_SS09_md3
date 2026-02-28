package org.example.hrm.exception;

import org.example.hrm.common.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.badRequest().body(
                ApiResponse.builder()
                        .status("FAIL")
                        .message(ex.getMessage())
                        .data(null)
                        .build()
        );
    }

    @ExceptionHandler(InvalidFileException.class)
    public ResponseEntity<ApiResponse<?>> handleInvalidFile(InvalidFileException ex) {
        return ResponseEntity.badRequest().body(
                ApiResponse.builder()
                        .status("FAIL")
                        .message(ex.getMessage())
                        .data(null)
                        .build()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleOther(Exception ex) {
        return ResponseEntity.internalServerError().body(
                ApiResponse.builder()
                        .status("FAIL")
                        .message("Internal Server Error")
                        .data(null)
                        .build()
        );
    }
}