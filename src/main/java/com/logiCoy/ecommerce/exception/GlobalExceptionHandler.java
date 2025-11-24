package com.logiCoy.ecommerce.exception;

import com.logiCoy.ecommerce.dto.response.ApiResponse;
import org.slf4j.*;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

/**
 * Centralized exception handler to return uniform API responses and log errors.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // handle entity not found
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFound(NotFoundException ex) {
        log.warn("NotFound: {}", ex.getMessage());
        ApiResponse<Void> resp = ApiResponse.error(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resp);
    }

    // handle validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .reduce((a,b)->a + "; " + b).orElse("Validation failed");
        log.info("Validation failed: {}", msg);
        ApiResponse<Void> resp = ApiResponse.error(msg);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resp);
    }

    // generic fallback
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneric(Exception ex) {
        log.error("Unhandled error:", ex);
        ApiResponse<Void> resp = ApiResponse.error("Internal server error");
        // Do not return stack traces in prod; only debug field in dev (configurable)
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
    }
}
