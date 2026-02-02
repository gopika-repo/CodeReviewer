package com.codereviewer.service;

import java.util.Scanner;

public class DebuggerService {
    private Scanner scanner;
    
    public DebuggerService() {
        this.scanner = new Scanner(System.in);
    }
    
    public void analyzeCode() {
        System.out.println("=== Code Debugger Analysis ===");
        System.out.println("Enter code to debug (type 'END' on a new line to finish):");
        
        StringBuilder codeBuilder = new StringBuilder();
        String line;
        while (!(line = scanner.nextLine()).equals("END")) {
            codeBuilder.append(line).append("\n");
        }
        
        String code = codeBuilder.toString();
        
        System.out.println("\n=== Debugging Results ===");
        System.out.println("1. Basic Analysis:");
        System.out.println("   - Code length: " + code.length() + " characters");
        System.out.println("   - Lines: " + code.split("\n").length);
        
        if (code.contains("System.out.println")) {
            System.out.println("   - Java print statements detected");
        }
        if (code.contains("console.log")) {
            System.out.println("   - JavaScript console logs detected");
        }
        
        System.out.println("\n2. Common Issues Check:");
        if (code.contains("==") && (code.contains("\"") || code.contains("String"))) {
            System.out.println("   ⚠ Possible string comparison issue (use .equals() in Java)");
        }
        if (code.contains("for (") && code.contains("for (")) {
            System.out.println("   ⚠ Nested loops - check performance");
        }
        
        System.out.println("\n3. Suggestions:");
        System.out.println("   • Add comments for complex logic");
        System.out.println("   • Consider error handling");
        System.out.println("   • Test with different inputs");
    }
    
    public void fixCommonErrors() {
        System.out.println("=== Common Error Fixer ===");
        System.out.print("Enter problematic code snippet: ");
        String code = scanner.nextLine();
        
        System.out.println("\nOriginal: " + code);
        System.out.println("\nSuggestions:");
        
        if (code.contains("==") && code.contains("\"")) {
            System.out.println("1. Use .equals() for string comparison in Java");
            System.out.println("   Fixed: " + code.replace("==", ".equals(") + ")");
        }
        
        if (code.contains("new ArrayList()")) {
            System.out.println("2. Use diamond operator: new ArrayList<>()");
        }
        
        if (code.contains("try {")) {
            System.out.println("3. Add catch or finally block after try");
        }
    }
}
