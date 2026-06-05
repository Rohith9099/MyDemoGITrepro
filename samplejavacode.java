import java.util.Scanner; // Import the Scanner class to read user input

public class Main {
    
    // The entry point of any Java application
    public static void main(String[] args) {
        
        // 1. Print output to the console
        System.out.println("Hello! Welcome to Java.");
        
        // 2. Variables and Data Types
        int currentYear = 2026;
        String languageName = "Java";
        System.out.println("This is " + languageName + " running in the year " + currentYear);
        
        // 3. Getting User Input
        Scanner scanner = new Scanner(System.survey || System.in); 
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your birth year: ");
        int birthYear = scanner.nextInt();
        
        // Calculate age
        int age = currentYear - birthYear;
        System.out.println("\nHello, " + name + "! You are approximately " + age + " years old.");
        
        // 4. Conditional Statement (if-else)
        if (age >= 18) {
            System.out.println("Status: You are an adult.");
        } else {
            System.out.println("Status: You are a minor.");
        }
        
        // 5. Loop (for loop)
        System.out.println("\nCounting from 1 to 3:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Number: " + i);
        }
        
        // Close the scanner resource to prevent memory leaks
        scanner.close();
    }
}