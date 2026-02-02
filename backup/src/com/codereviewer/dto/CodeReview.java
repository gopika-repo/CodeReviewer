package com.codereviewer.dto;

import java.sql.Timestamp;

public class CodeReview {
    private int reviewId;
    private int submissionId;
    private String reviewText;
    private String suggestions;
    private int complexityScore;
    private String securityIssues;
    private Timestamp reviewedAt;
    
    public CodeReview() {}
    
    public CodeReview(int submissionId, String reviewText, String suggestions) {
        this.submissionId = submissionId;
        this.reviewText = reviewText;
        this.suggestions = suggestions;
    }
    
    public int getReviewId() { return reviewId; }
    public void setReviewId(int reviewId) { this.reviewId = reviewId; }
    
    public int getSubmissionId() { return submissionId; }
    public void setSubmissionId(int submissionId) { this.submissionId = submissionId; }
    
    public String getReviewText() { return reviewText; }
    public void setReviewText(String reviewText) { this.reviewText = reviewText; }
    
    public String getSuggestions() { return suggestions; }
    public void setSuggestions(String suggestions) { this.suggestions = suggestions; }
    
    public int getComplexityScore() { return complexityScore; }
    public void setComplexityScore(int complexityScore) { this.complexityScore = complexityScore; }
    
    public String getSecurityIssues() { return securityIssues; }
    public void setSecurityIssues(String securityIssues) { this.securityIssues = securityIssues; }
    
    public Timestamp getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(Timestamp reviewedAt) { this.reviewedAt = reviewedAt; }
    
    @Override
    public String toString() {
        return "=== Code Review ===\n" +
               "Review ID: " + reviewId + 
               "\nSubmission ID: " + submissionId + 
               "\nComplexity Score: " + complexityScore + "/10" +
               "\nReview: " + reviewText + 
               "\nSuggestions: " + suggestions + 
               "\nSecurity Issues: " + (securityIssues != null ? securityIssues : "None") +
               "\nReviewed at: " + reviewedAt;
    }
}
