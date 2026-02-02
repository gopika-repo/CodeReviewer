package com.codereviewer.service;

import com.codereviewer.daoimpl.CodeReviewDAOImpl;
import com.codereviewer.daoimpl.CodeSubmissionDAOImpl;
import com.codereviewer.dto.CodeReview;           // ADD THIS
import com.codereviewer.dto.CodeSubmission;       // ADD THIS
import java.util.List;
import java.util.Scanner;
import com.codereviewer.dto.CodeReview;
import com.codereviewer.dto.CodeSubmission;

// KEEP ALL YOUR ORIGINAL CODE BELOW - DON'T CHANGE ANYTHING ELSE
// Just paste your original class body here
public class CodeReviewService {
    private CodeSubmissionDAOImpl submissionDAO;
    private CodeReviewDAOImpl reviewDAO;
    private Scanner scanner;
    
    public CodeReviewService() {
        this.submissionDAO = new CodeSubmissionDAOImpl();
        this.reviewDAO = new CodeReviewDAOImpl();
        this.scanner = new Scanner(System.in);
    }
    
    public void reviewCode() {
        System.out.println("=== Submit Code for Review ===");
        System.out.print("Enter programming language (java/javascript/python): ");
        String language = scanner.nextLine();
        
        System.out.println("Enter your code (type 'END' on a new line to finish):");
        StringBuilder codeBuilder = new StringBuilder();
        String line;
        while (!(line = scanner.nextLine()).equals("END")) {
            codeBuilder.append(line).append("\n");
        }
        
        String code = codeBuilder.toString();
        CodeSubmission submission = new CodeSubmission(code, language);
        
        boolean hasErrors = detectErrors(code, language);
        submission.setHasErrors(hasErrors);
        
        if (hasErrors) {
            submission.setErrorMessage("Potential syntax or logic errors detected");
        }
        
        if (submissionDAO.addSubmission(submission)) {
            System.out.println("✓ Code submitted successfully! Submission ID: " + submission.getSubmissionId());
            generateReview(submission);
        } else {
            System.out.println("✗ Failed to submit code.");
        }
    }
    
    private boolean detectErrors(String code, String language) {
        if (language.equalsIgnoreCase("java")) {
            return !code.contains("public class") || code.contains("System.exit");
        } else if (language.equalsIgnoreCase("javascript")) {
            return code.contains("eval(") || !code.contains("function");
        }
        return false;
    }
    
    private void generateReview(CodeSubmission submission) {
        System.out.println("\n=== Generating AI Code Review ===");
        
        String code = submission.getCodeText();
        String language = submission.getLanguage();
        
        int lines = code.split("\n").length;
        int complexityScore = Math.min(lines / 5, 10);
        
        String reviewText = "Code submitted in " + language + ". ";
        reviewText += "Total lines: " + lines + ". ";
        
        String suggestions = "";
        if (lines < 10) {
            reviewText += "Code is simple and straightforward. ";
            suggestions = "Consider adding more comments for complex logic.";
        } else if (lines < 50) {
            reviewText += "Code has moderate complexity. ";
            suggestions = "Consider breaking down into smaller functions.";
        } else {
            reviewText += "Code is complex. ";
            suggestions = "Refactor into smaller, reusable components.";
        }
        
        String securityIssues = "";
        if (code.contains("System.exit") || code.contains("Runtime.exec")) {
            securityIssues = "Potential security risk: System termination calls detected.";
        } else if (code.contains("eval(")) {
            securityIssues = "Security risk: eval() function usage detected.";
        } else if (code.contains("SELECT *") || code.contains("DROP TABLE")) {
            securityIssues = "Potential SQL injection risk.";
        }
        
        if (code.contains("for (") && code.contains("for (")) {
            suggestions += " Nested loops detected - consider optimizing.";
        }
        
        CodeReview review = new CodeReview(
            submission.getSubmissionId(),
            reviewText,
            suggestions
        );
        review.setComplexityScore(complexityScore);
        review.setSecurityIssues(securityIssues);
        
        if (reviewDAO.addReview(review)) {
            System.out.println("✓ Code review generated successfully!");
            System.out.println(review);
        } else {
            System.out.println("✗ Failed to generate review.");
        }
    }
    
    public void viewAllSubmissions() {
        List<CodeSubmission> submissions = submissionDAO.getAllSubmissions();
        
        System.out.println("\n=== All Code Submissions ===");
        if (submissions.isEmpty()) {
            System.out.println("No submissions found.");
        } else {
            for (CodeSubmission submission : submissions) {
                System.out.println(submission);
                System.out.println("Code Preview: " + 
                    submission.getCodeText().substring(0, Math.min(50, submission.getCodeText().length())) + "...");
                System.out.println("---");
            }
        }
    }
    
    public void viewReviewsForSubmission() {
        System.out.print("Enter Submission ID to view reviews: ");
        int submissionId = Integer.parseInt(scanner.nextLine());
        
        List<CodeReview> reviews = reviewDAO.getReviewsBySubmissionId(submissionId);
        
        System.out.println("\n=== Reviews for Submission " + submissionId + " ===");
        if (reviews.isEmpty()) {
            System.out.println("No reviews found for this submission.");
        } else {
            for (CodeReview review : reviews) {
                System.out.println(review);
                System.out.println("---");
            }
        }
    }
    
    public void viewSubmissionsWithErrors() {
        List<CodeSubmission> submissions = submissionDAO.getSubmissionsWithErrors();
        
        System.out.println("\n=== Submissions with Errors ===");
        if (submissions.isEmpty()) {
            System.out.println("No submissions with errors found.");
        } else {
            for (CodeSubmission submission : submissions) {
                System.out.println(submission);
                System.out.println("Error: " + submission.getErrorMessage());
                System.out.println("---");
            }
        }
    }
}
