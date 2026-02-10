package com.qualifier.bfhl.controller;

import com.qualifier.bfhl.dto.BfhlRequest;
import com.qualifier.bfhl.dto.BfhlResponse;
import com.qualifier.bfhl.service.BfhlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller for BFHL API
 * Provides health check and BFHL endpoints
 * NO LOMBOK - Manual Constructor
 */
@RestController
@CrossOrigin(origins = "*")
public class BfhlController {

    private static final String OFFICIAL_EMAIL = "jagpreet.27@chitkara.edu.in";

    private final BfhlService bfhlService;

    // Manual Constructor
    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    /**
     * Health check endpoint
     * GET /health
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("is_success", true);
        response.put("official_email", OFFICIAL_EMAIL);
        return ResponseEntity.ok(response);
    }

    /**
     * BFHL endpoint - Process various operations
     * POST /bfhl
     */
    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> processBfhl(@RequestBody BfhlRequest request) {
        try {
            Object result = bfhlService.processRequest(request);
            BfhlResponse response = new BfhlResponse(true, OFFICIAL_EMAIL, result);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            BfhlResponse errorResponse = new BfhlResponse(
                    false,
                    OFFICIAL_EMAIL,
                    "Error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    /**
     * Global exception handler for all unhandled exceptions
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handleException(Exception e) {
        BfhlResponse errorResponse = new BfhlResponse(
                false,
                OFFICIAL_EMAIL,
                "Error: " + e.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
