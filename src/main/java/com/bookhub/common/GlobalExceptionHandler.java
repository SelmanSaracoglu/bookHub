package com.bookhub.common;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    record ApiError(String message, Map<String, String> errors, String path) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex,
                                                     org.springframework.web.context.request.WebRequest req) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(fe -> fieldErrors.put(fe.getField(), fe.getDefaultMessage()));
        String path = req.getDescription(false).replace("uri=", "");
        return ResponseEntity.badRequest()
                .body(new ApiError("Validation failed", fieldErrors, path));
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiError> handleNotFound(ResponseStatusException ex,
                                                   org.springframework.web.context.request.WebRequest req) {
        String path = req.getDescription(false).replace("uri=", "");
        return ResponseEntity.status(ex.getStatusCode())
                .body(new ApiError(ex.getReason(), null, path));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleConstraint(DataIntegrityViolationException ex,
                                                     org.springframework.web.context.request.WebRequest req) {
        String path = req.getDescription(false).replace("uri=", "");
        // Örn: ISBN unique ihlali → 409
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError("Constraint violation", Map.of("detail", rootMsg(ex)), path));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex,
                                                  org.springframework.web.context.request.WebRequest req) {
        String path = req.getDescription(false).replace("uri=", "");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError("Internal error", Map.of("detail", rootMsg(ex)), path));
    }

    private String rootMsg(Throwable t) {
        Throwable r = t;
        while (r.getCause() != null) r = r.getCause();
        return r.getMessage();
    }
}
