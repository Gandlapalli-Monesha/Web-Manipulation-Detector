package com.detector.model;

public class ScanResult {

    private String textContent;
    private String flags;
    private int score;
    private double confidence;
    private boolean clean;

    public ScanResult() {}

    public ScanResult(String textContent, String flags, int score, double confidence, boolean clean) {
        this.textContent = textContent;
        this.flags = flags;
        this.score = score;
        this.confidence = confidence;
        this.clean = clean;
    }

    // Getters and Setters

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }

    public String getFlags() {
        return flags;
    }

    public void setFlags(String flags) {
        this.flags = flags;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public boolean isClean() {
        return clean;
    }

    public void setClean(boolean clean) {
        this.clean = clean;
    }
}