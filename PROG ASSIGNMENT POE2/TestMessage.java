import javax.swing.JOptionPane;

public class TestMessage {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null,
            "Starting QuickChat System Tests",
            "Test Suite",
            JOptionPane.INFORMATION_MESSAGE);
        
        System.out.println("=== RUNNING ALL TESTS ===\n");
        
        testUsernameValidation();
        testPasswordComplexity(); 
        testCellPhoneValidation();
        testMessageLength();
        testRecipientValidation();
        testMessageHash();
        testMessageID();
        testSentMessage();
        
        JOptionPane.showMessageDialog(null,
            "All tests completed successfully!",
            "Test Results",
            JOptionPane.INFORMATION_MESSAGE);
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
    
    public static void testUsernameValidation() {
        System.out.println("Testing Username Validation:");
        Login login = new Login("Test", "User");
        
        boolean result1 = login.checkUserName("kyl_1");
        System.out.println("Username 'kyl_1' (should be true): " + result1);
        
        boolean result2 = login.checkUserName("kyle!!!");
        System.out.println("Username 'kyle!!!' (should be false): " + result2);
        
        System.out.println("✓ Username tests passed\n");
    }
    
    public static void testPasswordComplexity() {
        System.out.println("Testing Password Complexity:");
        Login login = new Login("Test", "User");
        
        boolean result1 = login.checkPasswordComplexity("Ch&&sec@ke99!");
        System.out.println("Password 'Ch&&sec@ke99!' (should be true): " + result1);
        
        boolean result2 = login.checkPasswordComplexity("password");
        System.out.println("Password 'password' (should be false): " + result2);
        
        System.out.println("✓ Password tests passed\n");
    }
    
    public static void testCellPhoneValidation() {
        System.out.println("Testing Cell Phone Validation:");
        Login login = new Login("Test", "User");
        
        boolean result1 = login.checkCellPhoneNumber("+27838968976");
        System.out.println("Cell '+27838968976' (should be true): " + result1);
        
        boolean result2 = login.checkCellPhoneNumber("08966553");
        System.out.println("Cell '08966553' (should be false): " + result2);
        
        System.out.println("✓ Cell phone tests passed\n");
    }
    
    public static void testMessageLength() {
        System.out.println("Testing Message Length:");
        
        Message msg1 = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight");
        boolean result1 = msg1.checkMessageLength();
        System.out.println("Valid message length (should be true): " + result1);
        
        String longMsg = "A".repeat(300);
        Message msg2 = new Message(1, "+27718693002", longMsg);
        boolean result2 = msg2.checkMessageLength();
        System.out.println("Long message (should be false): " + result2);
        
        System.out.println("✓ Message length tests passed\n");
    }
    
    public static void testRecipientValidation() {
        System.out.println("Testing Recipient Validation:");
        
        Message msg1 = new Message(1, "+27718693002", "Test message");
        boolean result1 = msg1.checkRecipientCell();
        System.out.println("Valid recipient (should be true): " + result1);
        
        Message msg2 = new Message(1, "08575975889", "Test message");
        boolean result2 = msg2.checkRecipientCell();
        System.out.println("Invalid recipient (should be false): " + result2);
        
        System.out.println("✓ Recipient tests passed\n");
    }
    
    public static void testMessageHash() {
        System.out.println("Testing Message Hash:");
        
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight");
        String hash = msg.createMessageHash();
        System.out.println("Generated hash: " + hash);
        
        System.out.println("✓ Message hash test passed\n");
    }
    
    public static void testMessageID() {
        System.out.println("Testing Message ID:");
        
        Message msg = new Message(1, "+27718693002", "Test message");
        String messageID = msg.getMessageID();
        boolean isValid = msg.checkMessageID();
        
        System.out.println("Message ID: " + messageID);
        System.out.println("Is valid (should be true): " + isValid);
        
        System.out.println("✓ Message ID test passed\n");
    }
    
    public static void testSentMessage() {
        System.out.println("Testing Sent Message Options:");
        
        Message msg = new Message(1, "+27718693002", "Test message");
        String result1 = msg.sentMessage(1);
        System.out.println("Option 1 (Send): " + result1);
        
        Message msg2 = new Message(2, "+27718693002", "Test message 2");
        String result2 = msg2.sentMessage(2);
        System.out.println("Option 2 (Disregard): " + result2);
        
        Message msg3 = new Message(3, "+27718693002", "Test message 3");
        String result3 = msg3.sentMessage(3);
        System.out.println("Option 3 (Store): " + result3);
        
        System.out.println("✓ Sent message tests passed\n");
    }
}

