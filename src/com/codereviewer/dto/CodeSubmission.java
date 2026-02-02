package com.codereviewer.dto;

import java.sql.Timestamp;

public class CodeSubmission {
    private int submissionId;
    private String codeText;
    private String language;
    private Timestamp submittedAt;
    private boolean hasErrors;
    private String errorMessage;
    
    public CodeSubmission() {}
    
    public CodeSubmission(String codeText, String language) {
        this.codeText = codeText;
        this.language = language;
    }
    
    public int getSubmissionId() { return submissionId; }
    public void setSubmissionId(int submissionId) { this.submissionId = submissionId; }
    
    public String getCodeText() { return codeText; }
    public void setCodeText(String codeText) { this.codeText = codeText; }
    
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    
    public Timestamp getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(Timestamp submittedAt) { this.submittedAt = submittedAt; }
    
    public boolean isHasErrors() { return hasErrors; }
    public void setHasErrors(boolean hasErrors) { this.hasErrors = hasErrors; }
    
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    
    @Override
    public String toString() {
        return "Submission ID: " + submissionId + 
               "\nLanguage: " + language + 
               "\nSubmitted: " + submittedAt + 
               "\nHas Errors: " + hasErrors;
    }
}
