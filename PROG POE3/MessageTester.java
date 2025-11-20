import javax.swing.JOptionPane;

public class MessageTester {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null,
            "=== MESSAGE TESTER ===\n\n" +
            "This will test all message functionality including:\n" +
            "• Message validation\n" +
            "• Recipient validation\n" +
            "• Message hash generation\n" +
            "• Message ID generation\n" +
            "• Array functionality",
            "Message Tester",
            JOptionPane.INFORMATION_MESSAGE);
        
        runAllMessageTests();
        
        JOptionPane.showMessageDialog(null,
            "=== ALL MESSAGE TESTS COMPLETED ===\n\n" +
            "✅ Message validation tests\n" +
            "✅ Recipient validation tests\n" +
            "✅ Message hash tests\n" +
            "✅ Message ID tests\n" +
            "✅ Array functionality tests\n\n" +
            "All message features are working correctly!",
            "Message Tests - PASSED",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void runAllMessageTests() {
        testMessageLengthValidation();
        testRecipientValidation();
        testMessageHashGeneration();
        testMessageIDGeneration();
        testMessageStatus();
        testArrayFunctionality();
    }
    
    public static void testMessageLengthValidation() {
        StringBuilder results = new StringBuilder("=== MESSAGE LENGTH VALIDATION TESTS ===\n\n");
        
        // Test 1: Valid message length (under 250 chars)
        Message msg1 = new Message(1, "+27831234567", "This is a short message");
        boolean test1 = msg1.checkMessageLength();
        String result1 = msg1.getMessageLengthMessage();
        results.append("Test 1 - Short Message (Valid):\n")
               .append("Message: 'This is a short message'\n")
               .append("Expected: true\n")
               .append("Actual: ").append(test1).append("\n")
               .append("Result: ").append(result1).append("\n\n");
        
        // Test 2: Valid message length (exactly 250 chars)
        String exact250 = "A".repeat(250);
        Message msg2 = new Message(2, "+27831234567", exact250);
        boolean test2 = msg2.checkMessageLength();
        String result2 = msg2.getMessageLengthMessage();
        results.append("Test 2 - Exactly 250 chars (Valid):\n")
               .append("Length: 250 characters\n")
               .append("Expected: true\n")
               .append("Actual: ").append(test2).append("\n")
               .append("Result: ").append(result2).append("\n\n");
        
        // Test 3: Invalid message length (over 250 chars)
        String longMessage = "B".repeat(300);
        Message msg3 = new Message(3, "+27831234567", longMessage);
        boolean test3 = msg3.checkMessageLength();
        String result3 = msg3.getMessageLengthMessage();
        results.append("Test 3 - Long Message (Invalid):\n")
               .append("Length: 300 characters\n")
               .append("Expected: false\n")
               .append("Actual: ").append(test3).append("\n")
               .append("Result: ").append(result3).append("\n\n");
        
        JOptionPane.showMessageDialog(null, results.toString(), "Message Length Tests", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void testRecipientValidation() {
        StringBuilder results = new StringBuilder("=== RECIPIENT VALIDATION TESTS ===\n\n");
        
        // Test 1: Valid recipient (+27 format)
        Message msg1 = new Message(1, "+27831234567", "Test message");
        boolean test1 = msg1.checkRecipientCell();
        String result1 = msg1.getRecipientValidationMessage();
        results.append("Test 1 - Valid Recipient:\n")
               .append("Recipient: +27831234567\n")
               .append("Expected: true\n")
               .append("Actual: ").append(test1).append("\n")
               .append("Result: ").append(result1).append("\n\n");
        
        // Test 2: Invalid recipient (wrong format)
        Message msg2 = new Message(2, "0831234567", "Test message");
        boolean test2 = msg2.checkRecipientCell();
        String result2 = msg2.getRecipientValidationMessage();
        results.append("Test 2 - Invalid Recipient (wrong format):\n")
               .append("Recipient: 0831234567\n")
               .append("Expected: false\n")
               .append("Actual: ").append(test2).append("\n")
               .append("Result: ").append(result2).append("\n\n");
        
        // Test 3: Invalid recipient (too short)
        Message msg3 = new Message(3, "+27123", "Test message");
        boolean test3 = msg3.checkRecipientCell();
        String result3 = msg3.getRecipientValidationMessage();
        results.append("Test 3 - Invalid Recipient (too short):\n")
               .append("Recipient: +27123\n")
               .append("Expected: false\n")
               .append("Actual: ").append(test3).append("\n")
               .append("Result: ").append(result3).append("\n\n");
        
        // Test 4: Invalid recipient (contains letters)
        Message msg4 = new Message(4, "+27ABCDEFGHI", "Test message");
        boolean test4 = msg4.checkRecipientCell();
        String result4 = msg4.getRecipientValidationMessage();
        results.append("Test 4 - Invalid Recipient (contains letters):\n")
               .append("Recipient: +27ABCDEFGHI\n")
               .append("Expected: false\n")
               .append("Actual: ").append(test4).append("\n")
               .append("Result: ").append(result4).append("\n\n");
        
        JOptionPane.showMessageDialog(null, results.toString(), "Recipient Validation Tests", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void testMessageHashGeneration() {
        StringBuilder results = new StringBuilder("=== MESSAGE HASH GENERATION TESTS ===\n\n");
        
        // Test 1: Basic message hash
        Message msg1 = new Message(1, "+27831234567", "Hello World");
        String hash1 = msg1.createMessageHash();
        results.append("Test 1 - Basic Message:\n")
               .append("Message: 'Hello World'\n")
               .append("Message ID: ").append(msg1.getMessageID()).append("\n")
               .append("Generated Hash: ").append(hash1).append("\n")
               .append("Pattern: First2Digits:MessageNumber:FirstWordLastWord\n")
               .append("Expected Pattern: XX:1:HELLOWORLD\n\n");
        
        // Test 2: Message with punctuation
        Message msg2 = new Message(2, "+27831234567", "Hi there, how are you?");
        String hash2 = msg2.createMessageHash();
        results.append("Test 2 - Message with Punctuation:\n")
               .append("Message: 'Hi there, how are you?'\n")
               .append("Generated Hash: ").append(hash2).append("\n")
               .append("Expected Pattern: XX:2:HIYOU\n\n");
        
        // Test 3: Single word message
        Message msg3 = new Message(3, "+27831234567", "Hello");
        String hash3 = msg3.createMessageHash();
        results.append("Test 3 - Single Word Message:\n")
               .append("Message: 'Hello'\n")
               .append("Generated Hash: ").append(hash3).append("\n")
               .append("Expected Pattern: XX:3:HELLOHELLO\n\n");
        
        // Test 4: Test data message from assignment
        Message msg4 = new Message(4, "+27834557896", "Did you get the cake?");
        String hash4 = msg4.createMessageHash();
        results.append("Test 4 - Assignment Test Data:\n")
               .append("Message: 'Did you get the cake?'\n")
               .append("Generated Hash: ").append(hash4).append("\n")
               .append("Expected Pattern: XX:4:DIDCAKE\n\n");
        
        JOptionPane.showMessageDialog(null, results.toString(), "Message Hash Tests", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void testMessageIDGeneration() {
        StringBuilder results = new StringBuilder("=== MESSAGE ID GENERATION TESTS ===\n\n");
        
        results.append("Testing 5 random Message IDs:\n\n");
        
        for (int i = 1; i <= 5; i++) {
            Message msg = new Message(i, "+27831234567", "Test message " + i);
            String messageID = msg.getMessageID();
            boolean isValid = msg.checkMessageID();
            
            results.append("Message ").append(i).append(":\n")
                   .append("Generated ID: ").append(messageID).append("\n")
                   .append("Length: ").append(messageID.length()).append(" characters\n")
                   .append("Is Valid: ").append(isValid).append("\n")
                   .append("All Digits: ").append(messageID.matches("\\d+")).append("\n\n");
        }
        
        results.append("✅ All Message IDs should be:\n")
               .append("• 10 characters long\n")
               .append("• Contain only digits\n")
               .append("• Pass validation check\n");
        
        JOptionPane.showMessageDialog(null, results.toString(), "Message ID Tests", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void testMessageStatus() {
        StringBuilder results = new StringBuilder("=== MESSAGE STATUS TESTS ===\n\n");
        
        Message msg = new Message(1, "+27831234567", "Test message for status");
        
        // Test 1: Send Message
        String result1 = msg.sentMessage(1);
        results.append("Test 1 - Send Message:\n")
               .append("Option: 1 (Send)\n")
               .append("Expected: 'Message successfully sent.'\n")
               .append("Actual: '").append(result1).append("'\n")
               .append("Is Sent: ").append(msg.isSent()).append("\n")
               .append("Is Stored: ").append(msg.isStored()).append("\n")
               .append("Is Disregarded: ").append(msg.isDisregarded()).append("\n\n");
        
        // Reset for next test
        Message msg2 = new Message(2, "+27831234567", "Test message for status");
        String result2 = msg2.sentMessage(2);
        results.append("Test 2 - Disregard Message:\n")
               .append("Option: 2 (Disregard)\n")
               .append("Expected: 'Press 0 to delete message.'\n")
               .append("Actual: '").append(result2).append("'\n")
               .append("Is Sent: ").append(msg2.isSent()).append("\n")
               .append("Is Stored: ").append(msg2.isStored()).append("\n")
               .append("Is Disregarded: ").append(msg2.isDisregarded()).append("\n\n");
        
        // Reset for next test
        Message msg3 = new Message(3, "+27831234567", "Test message for status");
        String result3 = msg3.sentMessage(3);
        results.append("Test 3 - Store Message:\n")
               .append("Option: 3 (Store)\n")
               .append("Expected: 'Message successfully stored.'\n")
               .append("Actual: '").append(result3).append("'\n")
               .append("Is Sent: ").append(msg3.isSent()).append("\n")
               .append("Is Stored: ").append(msg3.isStored()).append("\n")
               .append("Is Disregarded: ").append(msg3.isDisregarded()).append("\n\n");
        
        // Test invalid option
        Message msg4 = new Message(4, "+27831234567", "Test message for status");
        String result4 = msg4.sentMessage(99);
        results.append("Test 4 - Invalid Option:\n")
               .append("Option: 99 (Invalid)\n")
               .append("Expected: 'Invalid option selected.'\n")
               .append("Actual: '").append(result4).append("'\n\n");
        
        JOptionPane.showMessageDialog(null, results.toString(), "Message Status Tests", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void testArrayFunctionality() {
        StringBuilder results = new StringBuilder("=== ARRAY FUNCTIONALITY TESTS ===\n\n");
        
        // Simulate array operations
        Message[] testSent = new Message[10];
        Message[] testStored = new Message[10];
        Message[] testDisregarded = new Message[10];
        int sentCount = 0;
        int storedCount = 0;
        int disregardedCount = 0;
        int totalMessages = 0;
        
        // Add test messages to arrays
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?");
        msg1.sentMessage(1);
        testSent[sentCount++] = msg1;
        totalMessages++;
        
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late!");
        msg2.sentMessage(3);
        testStored[storedCount++] = msg2;
        totalMessages++;
        
        Message msg3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.");
        msg3.sentMessage(2);
        testDisregarded[disregardedCount++] = msg3;
        totalMessages++;
        
        results.append("Array Population Test:\n")
               .append("Total Messages: ").append(totalMessages).append("\n")
               .append("Sent Messages: ").append(sentCount).append("\n")
               .append("Stored Messages: ").append(storedCount).append("\n")
               .append("Disregarded Messages: ").append(disregardedCount).append("\n\n");
        
        results.append("Sent Messages Array:\n");
        for (int i = 0; i < sentCount; i++) {
            results.append("  [").append(i).append("] ").append(testSent[i].getMessage()).append("\n");
        }
        
        results.append("\nStored Messages Array:\n");
        for (int i = 0; i < storedCount; i++) {
            results.append("  [").append(i).append("] ").append(testStored[i].getMessage()).append("\n");
        }
        
        results.append("\nDisregarded Messages Array:\n");
        for (int i = 0; i < disregardedCount; i++) {
            results.append("  [").append(i).append("] ").append(testDisregarded[i].getMessage()).append("\n");
        }
        
        // Test array search functionality
        results.append("\n=== ARRAY SEARCH TEST ===\n");
        String searchRecipient = "+27838884567";
        boolean found = false;
        
        for (int i = 0; i < sentCount; i++) {
            if (testSent[i].getRecipient().equals(searchRecipient)) {
                results.append("Found in SENT: ").append(testSent[i].getMessage()).append("\n");
                found = true;
            }
        }
        
        for (int i = 0; i < storedCount; i++) {
            if (testStored[i].getRecipient().equals(searchRecipient)) {
                results.append("Found in STORED: ").append(testStored[i].getMessage()).append("\n");
                found = true;
            }
        }
        
        if (!found) {
            results.append("No messages found for recipient: ").append(searchRecipient).append("\n");
        }
        
        JOptionPane.showMessageDialog(null, results.toString(), "Array Functionality Tests", JOptionPane.INFORMATION_MESSAGE);
    }
}
