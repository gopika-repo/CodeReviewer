package com.codereviewer;

import com.codereviewer.service.CodeReviewService;
import com.codereviewer.service.DebuggerService;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static CodeReviewService reviewService = new CodeReviewService();
    private static DebuggerService debuggerService = new DebuggerService();
    
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("   AI CODE REVIEWER & DEBUGGER");
        System.out.println("====================================");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            System.out.print("\nEnter your choice: ");
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    reviewService.reviewCode();
                    break;
                case "2":
                    reviewService.viewAllSubmissions();
                    break;
                case "3":
                    reviewService.viewReviewsForSubmission();
                    break;
                case "4":
                    reviewService.viewSubmissionsWithErrors();
                    break;
                case "5":
                    debuggerService.analyzeCode();
                    break;
                case "6":
                    debuggerService.fixCommonErrors();
                    break;
                case "7":
                    System.out.println("\n=== Database Statistics ===");
                    displayStatistics();
                    break;
                case "8":
                    System.out.println("\nThank you for using AI Code Reviewer & Debugger!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n============ MAIN MENU ============");
        System.out.println("1. Submit Code for AI Review");
        System.out.println("2. View All Submissions");
        System.out.println("3. View Reviews for Submission");
        System.out.println("4. View Submissions with Errors");
        System.out.println("5. Debug Code (Static Analysis)");
        System.out.println("6. Fix Common Errors");
        System.out.println("7. View Statistics");
        System.out.println("8. Exit");
        System.out.println("====================================");
    }
    
    private static void displayStatistics() {
        System.out.println("Feature coming soon...");
        System.out.println("(Would display total submissions, reviews, etc.)");
    }
}
