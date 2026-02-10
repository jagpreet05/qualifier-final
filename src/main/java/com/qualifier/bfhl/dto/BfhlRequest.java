package com.qualifier.bfhl.dto;

/**
 * Request DTO for BFHL API
 * Accepts one of: fibonacci, prime, lcm, hcf, or AI
 * NO LOMBOK - Manual Getters and Setters
 */
public class BfhlRequest {
    private Integer fibonacci;
    private int[] prime;
    private int[] lcm;
    private int[] hcf;
    private String AI;

    // Manual Getters
    public Integer getFibonacci() {
        return fibonacci;
    }

    public int[] getPrime() {
        return prime;
    }

    public int[] getLcm() {
        return lcm;
    }

    public int[] getHcf() {
        return hcf;
    }

    public String getAI() {
        return AI;
    }

    // Manual Setters
    public void setFibonacci(Integer fibonacci) {
        this.fibonacci = fibonacci;
    }

    public void setPrime(int[] prime) {
        this.prime = prime;
    }

    public void setLcm(int[] lcm) {
        this.lcm = lcm;
    }

    public void setHcf(int[] hcf) {
        this.hcf = hcf;
    }

    public void setAI(String AI) {
        this.AI = AI;
    }
}
