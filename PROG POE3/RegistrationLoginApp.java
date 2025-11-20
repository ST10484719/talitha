import javax.swing.JOptionPane;

public class RegistrationLoginApp {
    private static Message[] sentMessages = new Message[100];
    private static Message[] disregardedMessages = new Message[100];
    private static Message[] storedMessages = new Message[100];
    private static int sentCount = 0;
    private static int disregardedCount = 0;
    private static int storedCount = 0;
    private static int totalMessages = 0;
    private static Login currentUser = null;
    
    public static void main(String[] args) {
        showWelcomePopup();
        performRegistration();
        performLogin();
        populateTestData();
        showQuickChatMainMenu();
    }
    
    private static void showWelcomePopup() {
        JOptionPane.showMessageDialog(null,
            "Welcome to QuickChat!\n\n" +
            "You will now register and login to access the messaging system.",
            "QuickChat Welcome",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void performRegistration() {
        boolean registrationSuccessful = false;
        
        while (!registrationSuccessful) {
            String firstName = JOptionPane.showInputDialog(null,
                "Enter your first name:",
                "Registration - Step 1",
                JOptionPane.QUESTION_MESSAGE);
            if (firstName == null) System.exit(0);
            
            String lastName = JOptionPane.showInputDialog(null,
                "Enter your last name:",
                "Registration - Step 2", 
                JOptionPane.QUESTION_MESSAGE);
            if (lastName == null) System.exit(0);
            
            String username = JOptionPane.showInputDialog(null,
                "Enter username (must contain '_' and be ≤5 characters):\nExample: us_er",
                "Registration - Step 3",
                JOptionPane.QUESTION_MESSAGE);
            if (username == null) System.exit(0);
            
            String password = JOptionPane.showInputDialog(null,
                "Enter password (min 8 chars, capital, number, special char):\nExample: Password123!",
                "Registration - Step 4",
                JOptionPane.QUESTION_MESSAGE);
            if (password == null) System.exit(0);
            
            String cellPhone = JOptionPane.showInputDialog(null,
                "Enter South African cell number (+27 format):\nExample: +27831234567",
                "Registration - Step 5",
                JOptionPane.QUESTION_MESSAGE);
            if (cellPhone == null) System.exit(0);
            
            currentUser = new Login(firstName, lastName);
            String registrationResult = currentUser.registerUser(username, password, cellPhone);
            
            if (registrationResult.contains("User registered successfully")) {
                JOptionPane.showMessageDialog(null,
                    "Registration Successful!\n\n" +
                    "You can now login.",
                    "Registration Complete",
                    JOptionPane.INFORMATION_MESSAGE);
                registrationSuccessful = true;
            } else {
                JOptionPane.showMessageDialog(null,
                    registrationResult + "\n\nPlease try again.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private static void performLogin() {
        boolean loginSuccessful = false;
        int attempts = 0;
        
        while (!loginSuccessful && attempts < 3) {
            String username = JOptionPane.showInputDialog(null,
                "Enter your username:",
                "Login",
                JOptionPane.QUESTION_MESSAGE);
            if (username == null) System.exit(0);
            
            String password = JOptionPane.showInputDialog(null,
                "Enter your password:",
                "Login",
                JOptionPane.QUESTION_MESSAGE);
            if (password == null) System.exit(0);
            
            String loginStatus = currentUser.returnLoginStatus(username, password);
            
            if (loginStatus.contains("Welcome")) {
                JOptionPane.showMessageDialog(null,
                    loginStatus,
                    "Login Successful",
                    JOptionPane.INFORMATION_MESSAGE);
                loginSuccessful = true;
            } else {
                attempts++;
                int remaining = 3 - attempts;
                if (remaining > 0) {
                    JOptionPane.showMessageDialog(null,
                        loginStatus + "\n\nAttempts remaining: " + remaining,
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                        "Maximum login attempts exceeded. Please restart the application.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
                    System.exit(0);
                }
            }
        }
    }
    
    private static void populateTestData() {
        // Test Data Message 1 - Sent
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?");
        msg1.sentMessage(1);
        sentMessages[sentCount++] = msg1;
        totalMessages++;
        
        // Test Data Message 2 - Stored
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.");
        msg2.sentMessage(3);
        storedMessages[storedCount++] = msg2;
        totalMessages++;
        
        // Test Data Message 3 - Disregarded
        Message msg3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.");
        msg3.sentMessage(2);
        disregardedMessages[disregardedCount++] = msg3;
        totalMessages++;
        
        // Test Data Message 4 - Sent
        Message msg4 = new Message(4, "0838884567", "It is dinner time !");
        msg4.sentMessage(1);
        sentMessages[sentCount++] = msg4;
        totalMessages++;
        
        // Test Data Message 5 - Stored
        Message msg5 = new Message(5, "+27838884567", "Ok, I am leaving without you.");
        msg5.sentMessage(3);
        storedMessages[storedCount++] = msg5;
        totalMessages++;
        
        JOptionPane.showMessageDialog(null,
            "Test data loaded successfully!\n\n" +
            "5 test messages have been added to the system.",
            "Test Data Loaded",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void showQuickChatMainMenu() {
        boolean running = true;
        
        while (running) {
            String[] mainMenuOptions = {
                "Send Message",
                "Show Recently Sent Messages", 
                "Show Disregarded Messages",
                "Show Stored Messages",
                "Message Reports",
                "Quit"
            };
            
            int choice = JOptionPane.showOptionDialog(null,
                "=== QUICKCHAT MAIN MENU ===\n\n" +
                "Welcome " + currentUser.getFirstName() + "!\n\n" +
                "Choose an option:",
                "QuickChat Main Menu",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                mainMenuOptions,
                mainMenuOptions[0]);
            
            if (choice == -1) {
                running = false;
                continue;
            }
            
            switch (choice) {
                case 0:
                    sendMessage();
                    break;
                case 1:
                    showRecentlySentMessages();
                    break;
                case 2:
                    showDisregardedMessages();
                    break;
                case 3:
                    showStoredMessages();
                    break;
                case 4:
                    showReportsMenu();
                    break;
                case 5:
                    showQuitMessage();
                    running = false;
                    break;
            }
        }
    }
    
    private static void sendMessage() {
        String recipient = JOptionPane.showInputDialog(null,
            "Enter recipient cell number (+27 format):\nExample: +27831234567",
            "Send Message - Recipient",
            JOptionPane.QUESTION_MESSAGE);
        if (recipient == null) return;
        
        String messageText = JOptionPane.showInputDialog(null,
            "Enter your message (max 250 characters):",
            "Send Message - Content", 
            JOptionPane.QUESTION_MESSAGE);
        if (messageText == null) return;
        
        Message message = new Message(totalMessages + 1, recipient, messageText);
        
        // Validate message length
        if (!message.checkMessageLength()) {
            JOptionPane.showMessageDialog(null,
                message.getMessageLengthMessage(),
                "Message Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate recipient
        if (!message.checkRecipientCell()) {
            JOptionPane.showMessageDialog(null,
                message.getRecipientValidationMessage(),
                "Recipient Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Show validations passed
        JOptionPane.showMessageDialog(null,
            "Message ready to send.\nCell phone number successfully captured.",
            "Validation Successful",
            JOptionPane.INFORMATION_MESSAGE);
        
        message.showMessagePreview();
        
        String[] sendOptions = {"Send Message", "Disregard Message", "Store Message"};
        int option = JOptionPane.showOptionDialog(null,
            "Choose what to do with this message:",
            "Message Options",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            sendOptions,
            sendOptions[0]);
        
        if (option == -1) return;
        
        int convertedOption = option + 1;
        String result = message.sentMessage(convertedOption);
        
        JOptionPane.showMessageDialog(null, result, "Message Status", JOptionPane.INFORMATION_MESSAGE);
        
        // Add to appropriate array
        if (convertedOption == 1) {
            sentMessages[sentCount++] = message;
        } else if (convertedOption == 2) {
            disregardedMessages[disregardedCount++] = message;
        } else if (convertedOption == 3) {
            storedMessages[storedCount++] = message;
        }
        totalMessages++;
    }
    
    private static void showRecentlySentMessages() {
        if (sentCount == 0) {
            JOptionPane.showMessageDialog(null,
                "No sent messages found.\n\nSend some messages first!",
                "Recently Sent Messages",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder sb = new StringBuilder("=== RECENTLY SENT MESSAGES ===\n\n");
        
        for (int i = 0; i < sentCount; i++) {
            sb.append("Message ").append(i + 1).append(":\n")
              .append("To: ").append(sentMessages[i].getRecipient()).append("\n")
              .append("Message: ").append(sentMessages[i].getMessage()).append("\n")
              .append("ID: ").append(sentMessages[i].getMessageID()).append("\n")
              .append("Hash: ").append(sentMessages[i].getMessageHash()).append("\n\n");
        }
        
        sb.append("Total Sent Messages: ").append(sentCount);
        
        JOptionPane.showMessageDialog(null, sb.toString(), "Recently Sent Messages", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void showDisregardedMessages() {
        if (disregardedCount == 0) {
            JOptionPane.showMessageDialog(null,
                "No disregarded messages found.",
                "Disregarded Messages",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder sb = new StringBuilder("=== DISREGARDED MESSAGES ===\n\n");
        
        for (int i = 0; i < disregardedCount; i++) {
            sb.append("Message ").append(i + 1).append(":\n")
              .append("To: ").append(disregardedMessages[i].getRecipient()).append("\n")
              .append("Message: ").append(disregardedMessages[i].getMessage()).append("\n")
              .append("ID: ").append(disregardedMessages[i].getMessageID()).append("\n")
              .append("Hash: ").append(disregardedMessages[i].getMessageHash()).append("\n\n");
        }
        
        sb.append("Total Disregarded Messages: ").append(disregardedCount);
        
        JOptionPane.showMessageDialog(null, sb.toString(), "Disregarded Messages", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void showStoredMessages() {
        if (storedCount == 0) {
            JOptionPane.showMessageDialog(null,
                "No stored messages found.",
                "Stored Messages",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder sb = new StringBuilder("=== STORED MESSAGES ===\n\n");
        
        for (int i = 0; i < storedCount; i++) {
            sb.append("Message ").append(i + 1).append(":\n")
              .append("To: ").append(storedMessages[i].getRecipient()).append("\n")
              .append("Message: ").append(storedMessages[i].getMessage()).append("\n")
              .append("ID: ").append(storedMessages[i].getMessageID()).append("\n")
              .append("Hash: ").append(storedMessages[i].getMessageHash()).append("\n\n");
        }
        
        sb.append("Total Stored Messages: ").append(storedCount);
        
        JOptionPane.showMessageDialog(null, sb.toString(), "Stored Messages", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void showReportsMenu() {
        boolean inMenu = true;
        
        while (inMenu) {
            String[] reportOptions = {
                "Display All Sent Messages",
                "Find Longest Message", 
                "Search Message by ID",
                "Search by Recipient",
                "Delete Message by Hash",
                "Full Message Report",
                "Back to Main Menu"
            };
            
            int choice = JOptionPane.showOptionDialog(null,
                "=== MESSAGE REPORTS ===\n\n" +
                "Choose a report to generate:",
                "Message Reports",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                reportOptions,
                reportOptions[0]);
            
            if (choice == -1) {
                inMenu = false;
                continue;
            }
            
            switch (choice) {
                case 0:
                    displayAllSentMessages();
                    break;
                case 1:
                    findLongestMessage();
                    break;
                case 2:
                    searchMessageByID();
                    break;
                case 3:
                    searchByRecipient();
                    break;
                case 4:
                    deleteMessageByHash();
                    break;
                case 5:
                    displayFullReport();
                    break;
                case 6:
                    inMenu = false;
                    break;
            }
        }
    }
    
    private static void displayAllSentMessages() {
        if (sentCount == 0) {
            JOptionPane.showMessageDialog(null,
                "No sent messages found.",
                "All Sent Messages",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder sb = new StringBuilder("=== ALL SENT MESSAGES ===\n\n");
        
        for (int i = 0; i < sentCount; i++) {
            sb.append("Message ").append(i + 1).append(":\n")
              .append("To: ").append(sentMessages[i].getRecipient()).append("\n")
              .append("Message: ").append(sentMessages[i].getMessage()).append("\n\n");
        }
        
        JOptionPane.showMessageDialog(null, sb.toString(), "All Sent Messages", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void findLongestMessage() {
        if (sentCount == 0) {
            JOptionPane.showMessageDialog(null,
                "No sent messages found.",
                "Longest Message",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        Message longest = sentMessages[0];
        for (int i = 1; i < sentCount; i++) {
            if (sentMessages[i].getMessage().length() > longest.getMessage().length()) {
                longest = sentMessages[i];
            }
        }
        
        JOptionPane.showMessageDialog(null,
            "=== LONGEST SENT MESSAGE ===\n\n" +
            "Length: " + longest.getMessage().length() + " characters\n" +
            "Recipient: " + longest.getRecipient() + "\n" +
            "Message: " + longest.getMessage(),
            "Longest Message",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void searchMessageByID() {
        if (sentCount == 0) {
            JOptionPane.showMessageDialog(null,
                "No messages available for search.",
                "Search Message",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        String searchID = JOptionPane.showInputDialog(null,
            "Enter Message ID to search for:",
            "Search Message by ID",
            JOptionPane.QUESTION_MESSAGE);
        if (searchID == null) return;
        
        boolean found = false;
        for (int i = 0; i < sentCount; i++) {
            if (sentMessages[i].getMessageID().equals(searchID)) {
                JOptionPane.showMessageDialog(null,
                    "=== MESSAGE FOUND ===\n\n" +
                    "Message ID: " + sentMessages[i].getMessageID() + "\n" +
                    "Recipient: " + sentMessages[i].getRecipient() + "\n" +
                    "Message: " + sentMessages[i].getMessage(),
                    "Message Search Result",
                    JOptionPane.INFORMATION_MESSAGE);
                found = true;
                break;
            }
        }
        
        if (!found) {
            JOptionPane.showMessageDialog(null,
                "No message found with ID: " + searchID,
                "Search Result",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private static void searchByRecipient() {
        String searchRecipient = JOptionPane.showInputDialog(null,
            "Enter recipient number to search for:\nExample: +27831234567",
            "Search by Recipient",
            JOptionPane.QUESTION_MESSAGE);
        if (searchRecipient == null) return;
        
        StringBuilder sb = new StringBuilder("=== MESSAGES FOR RECIPIENT ===\n\n");
        sb.append("Searching for: ").append(searchRecipient).append("\n\n");
        
        boolean found = false;
        
        for (int i = 0; i < sentCount; i++) {
            if (sentMessages[i].getRecipient().equals(searchRecipient)) {
                sb.append("SENT: ").append(sentMessages[i].getMessage()).append("\n\n");
                found = true;
            }
        }
        
        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i].getRecipient().equals(searchRecipient)) {
                sb.append("STORED: ").append(storedMessages[i].getMessage()).append("\n\n");
                found = true;
            }
        }
        
        if (found) {
            JOptionPane.showMessageDialog(null, sb.toString(), "Recipient Search Results", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                "No messages found for recipient: " + searchRecipient,
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private static void deleteMessageByHash() {
        if (sentCount == 0) {
            JOptionPane.showMessageDialog(null,
                "No messages available to delete.",
                "Delete Message",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        String searchHash = JOptionPane.showInputDialog(null,
            "Enter Message Hash to delete:",
            "Delete Message by Hash",
            JOptionPane.QUESTION_MESSAGE);
        if (searchHash == null) return;
        
        boolean found = false;
        for (int i = 0; i < sentCount; i++) {
            if (sentMessages[i].getMessageHash().equals(searchHash)) {
                String deletedMessage = sentMessages[i].getMessage();
                
                // Shift array elements
                for (int j = i; j < sentCount - 1; j++) {
                    sentMessages[j] = sentMessages[j + 1];
                }
                sentCount--;
                sentMessages[sentCount] = null;
                
                JOptionPane.showMessageDialog(null,
                    "Message successfully deleted:\n\"" + deletedMessage + "\"",
                    "Message Deleted",
                    JOptionPane.INFORMATION_MESSAGE);
                found = true;
                break;
            }
        }
        
        if (!found) {
            JOptionPane.showMessageDialog(null,
                "No message found with hash: " + searchHash,
                "Delete Message",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private static void displayFullReport() {
        if (sentCount == 0) {
            JOptionPane.showMessageDialog(null,
                "No sent messages found.",
                "Full Report",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder sb = new StringBuilder("=== FULL MESSAGE REPORT ===\n\n");
        
        for (int i = 0; i < sentCount; i++) {
            sb.append("Message ").append(i + 1).append(":\n")
              .append("Message Hash: ").append(sentMessages[i].getMessageHash()).append("\n")
              .append("Recipient: ").append(sentMessages[i].getRecipient()).append("\n")
              .append("Message: ").append(sentMessages[i].getMessage()).append("\n\n");
        }
        
        JOptionPane.showMessageDialog(null, sb.toString(), "Full Message Report", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void showQuitMessage() {
        JOptionPane.showMessageDialog(null,
            "=== QUICKCHAT SUMMARY ===\n\n" +
            "Thank you for using QuickChat!\n\n" +
            "Final Statistics:\n" +
            "• Total Messages: " + totalMessages + "\n" +
            "• Sent: " + sentCount + "\n" +
            "• Stored: " + storedCount + "\n" +
            "• Disregarded: " + disregardedCount + "\n\n" +
            "Goodbye!",
            "QuickChat - Goodbye",
            JOptionPane.INFORMATION_MESSAGE);
    }
}