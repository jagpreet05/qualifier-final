package com.qualifier.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response DTO for BFHL API
 * Returns success status, official email, and data
 * NO LOMBOK - Manual Constructors, Getters and Setters
 */
public class BfhlResponse {
    @JsonProperty("is_success")
    private boolean isSuccess;

    @JsonProperty("official_email")
    private String officialEmail;

    private Object data;

    // No-Args Constructor
    public BfhlResponse() {
    }

    // All-Args Constructor
    public BfhlResponse(boolean isSuccess, String officialEmail, Object data) {
        this.isSuccess = isSuccess;
        this.officialEmail = officialEmail;
        this.data = data;
    }

    // Manual Getters
    public boolean isSuccess() {
        return isSuccess;
    }

    public String getOfficialEmail() {
        return officialEmail;
    }

    public Object getData() {
        return data;
    }

    // Manual Setters
    public void setSuccess(boolean success) {
        isSuccess = success;
    }

    public void setOfficialEmail(String officialEmail) {
        this.officialEmail = officialEmail;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
