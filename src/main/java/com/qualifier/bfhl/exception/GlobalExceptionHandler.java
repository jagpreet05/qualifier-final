package com.qualifier.bfhl.exception;

import com.qualifier.bfhl.dto.BfhlResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Global Exception Handler for BFHL API
 * Ensures all exceptions return the strict error JSON format
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final String OFFICIAL_EMAIL = "jagpreet.27@chitkara.edu.in";

    /**
     * Handle all IllegalArgumentException
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<BfhlResponse> handleIllegalArgumentException(IllegalArgumentException e) {
        BfhlResponse errorResponse = new BfhlResponse(
            false, 
            OFFICIAL_EMAIL, 
            "Error: " + e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Handle all RuntimeException
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<BfhlResponse> handleRuntimeException(RuntimeException e) {
        BfhlResponse errorResponse = new BfhlResponse(
            false, 
            OFFICIAL_EMAIL, 
            "Error: " + e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    /**
     * Handle all other exceptions
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handleGenericException(Exception e) {
        BfhlResponse errorResponse = new BfhlResponse(
            false, 
            OFFICIAL_EMAIL, 
            "Error: " + e.getMessage()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
