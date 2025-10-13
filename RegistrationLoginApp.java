import java.util.Scanner;
import javax.swing.JOptionPane;

public class RegistrationLoginApp {
    private static int totalMessagesSent = 0;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Show welcome popup
        JOptionPane.showMessageDialog(null,
            "Welcome to the Registration System!",
            "QuickChat App",
            JOptionPane.INFORMATION_MESSAGE);
        
        System.out.println("# # # REGISTRATION # # #");
        
        // Get registration details
        String firstName = JOptionPane.showInputDialog(null,
            "Enter first name:",
            "Registration",
            JOptionPane.QUESTION_MESSAGE);
        if (firstName == null) System.exit(0);
        
        String lastName = JOptionPane.showInputDialog(null,
            "Enter last name:",
            "Registration", 
            JOptionPane.QUESTION_MESSAGE);
        if (lastName == null) System.exit(0);
        
        String cellPhone = JOptionPane.showInputDialog(null,
            "Enter phone number (+27000000000):",
            "Registration",
            JOptionPane.QUESTION_MESSAGE);
        if (cellPhone == null) System.exit(0);
        
        String username = JOptionPane.showInputDialog(null,
            "Enter username:",
            "Registration",
            JOptionPane.QUESTION_MESSAGE);
        if (username == null) System.exit(0);
        
        String password = JOptionPane.showInputDialog(null,
            "Enter password:",
            "Registration",
            JOptionPane.QUESTION_MESSAGE);
        if (password == null) System.exit(0);
        
        // Register user
        Login loginSystem = new Login(firstName, lastName);
        String registrationResult = loginSystem.registerUser(username, password, cellPhone);
        System.out.println(registrationResult);
        
        if (!registrationResult.contains("User registered successfully")) {
            System.exit(0);
        }
        
        // Login process
        System.out.println("\n## LOGIN ##");
        String loginUsername = JOptionPane.showInputDialog(null,
            "Enter username:",
            "Login",
            JOptionPane.QUESTION_MESSAGE);
        if (loginUsername == null) System.exit(0);
        
        String loginPassword = JOptionPane.showInputDialog(null,
            "Enter password:",
            "Login",
            JOptionPane.QUESTION_MESSAGE);
        if (loginPassword == null) System.exit(0);
        
        String loginStatus = loginSystem.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginStatus);
        
        if (loginStatus.contains("Welcome")) {
            // Start QuickChat
            startQuickChat(scanner);
        }
        
        scanner.close();
    }
    
    private static void startQuickChat(Scanner scanner) {
        System.out.println("\nYou may message would you like to enter");
        
        // Show QuickChat welcome popup
        JOptionPane.showMessageDialog(null,
            "Welcome to QuickChat!",
            "QuickChat",
            JOptionPane.INFORMATION_MESSAGE);
        
        showMainMenu(scanner);
    }
    
    private static void showMainMenu(Scanner scanner) {
        boolean running = true;
        
        while (running) {
            System.out.println("\nWelcome to QuickChat.");
            System.out.println("Choose an option:");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages"); 
            System.out.println("3) Quit");
            System.out.print("Enter option number: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    sendSingleMessage(scanner);
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null,
                        "Coming Soon.",
                        "QuickChat",
                        JOptionPane.INFORMATION_MESSAGE);
                    System.out.println("Coming Soon.");
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null,
                        "Thank you for using QuickChat!\nTotal messages sent: " + totalMessagesSent,
                        "Goodbye",
                        JOptionPane.INFORMATION_MESSAGE);
                    System.out.println("Total messages sent: " + totalMessagesSent);
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    running = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                        "Invalid option. Please choose 1-3.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    System.out.println("Invalid option. Please choose 1-3.");
            }
        }
    }
    
    private static void sendSingleMessage(Scanner scanner) {
        System.out.println("\nCreating message");
        
        String recipient = JOptionPane.showInputDialog(null,
            "Enter recipient number (including countrycode):",
            "New Message",
            JOptionPane.QUESTION_MESSAGE);
        if (recipient == null) return;
        
        String messageText = JOptionPane.showInputDialog(null,
            "Enter message (max 250 chars):", 
            "New Message",
            JOptionPane.QUESTION_MESSAGE);
        if (messageText == null) return;
        
        // Create message and show preview popup
        Message message = new Message(totalMessagesSent + 1, recipient, messageText);
        message.showMessagePreview();
        
        // Validate message
        if (!message.checkMessageLength()) {
            JOptionPane.showMessageDialog(null,
                message.getMessageLengthMessage(),
                "Message Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!message.checkRecipientCell()) {
            JOptionPane.showMessageDialog(null,
                message.getRecipientValidationMessage(),
                "Recipient Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Send options
        String[] options = {"Send Message", "Disregard Message", "Store Message"};
        int option = JOptionPane.showOptionDialog(null,
            "Choose an option for this message:",
            "Message Options",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);
        
        int convertedOption = option + 1;
        String result = message.sentMessage(convertedOption);
        
        JOptionPane.showMessageDialog(null,
            result,
            "Message Status",
            JOptionPane.INFORMATION_MESSAGE);
        
        if (convertedOption == 1) {
            totalMessagesSent++;
        }
    }
    
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
}