package com.qualifier.bfhl.dto;

/**
 * Request DTO for BFHL API
 * Accepts one of: fibonacci, prime, lcm, hcf, or AI
 */
public class BfhlRequest {
    private Integer fibonacci;
    private int[] prime;
    private int[] lcm;
    private int[] hcf;
    private String AI;

    public Integer getFibonacci() {
        return fibonacci;
    }

    public void setFibonacci(Integer fibonacci) {
        this.fibonacci = fibonacci;
    }

    public int[] getPrime() {
        return prime;
    }

    public void setPrime(int[] prime) {
        this.prime = prime;
    }

    public int[] getLcm() {
        return lcm;
    }

    public void setLcm(int[] lcm) {
        this.lcm = lcm;
    }

    public int[] getHcf() {
        return hcf;
    }

    public void setHcf(int[] hcf) {
        this.hcf = hcf;
    }

    public String getAI() {
        return AI;
    }

    public void setAI(String AI) {
        this.AI = AI;
    }
}
