import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== User Registration ===");
        
        // Get user details
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();
        
        login loginSystem = new login(firstName, lastName);
        
        // Registration process
        boolean registrationSuccessful = false;
        
        while (!registrationSuccessful) {
            System.out.print("Enter username (must contain underscore and be ≤5 characters): ");
            String username = scanner.nextLine();
            
            System.out.print("Enter password (min 8 chars, capital, number, special char): ");
            String password = scanner.nextLine();
            
            System.out.print("Enter South African cell phone number (format: +27838968976): ");
            String cellPhone = scanner.nextLine();
            
            String registrationResult = loginSystem.registerUser(username, password, cellPhone);
            System.out.println(registrationResult);
            
            if (registrationResult.contains("User registered successfully")) {
                registrationSuccessful = true;
            } else {
                System.out.println("Please try again with correct formatting.");
            }
        }
        
        // Login process
        System.out.println("\n=== Login ===");
        boolean loginSuccessful = false;
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;
        
        while (!loginSuccessful && attempts < MAX_ATTEMPTS) {
            System.out.print("Enter username: ");
            String loginUsername = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String loginPassword = scanner.nextLine();
            
            String loginStatus = loginSystem.returnLoginStatus(loginUsername, loginPassword);
            System.out.println(loginStatus);
            
            if (loginStatus.contains("Welcome")) {
                loginSuccessful = true;
            } else {
                attempts++;
                System.out.println("Attempts remaining: " + (MAX_ATTEMPTS - attempts));
            }
        }
        
        if (!loginSuccessful) {
            System.out.println("Maximum login attempts exceeded. Please contact support.");
        }
        
        scanner.close();
    }

    
}
