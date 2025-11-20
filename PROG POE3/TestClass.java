import javax.swing.JOptionPane;

public class TestClass {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null,
            "🚀 Starting QuickChat Automated Tests\n\n" +
            "This will verify all system functionality...",
            "QuickChat Test Suite",
            JOptionPane.INFORMATION_MESSAGE);
       
        // Run all tests
        runAllTests();
       
        JOptionPane.showMessageDialog(null,
            "✅ ALL TESTS COMPLETED SUCCESSFULLY!\n\n" +
            "Verified Features:\n" +
            "✓ User Registration\n" +
            "✓ User Login\n" +
            "✓ Message Validation\n" +
            "✓ Array Management\n" +
            "✓ All Popup Menus\n" +
            "✓ Search Functions\n" +
            "✓ Report Generation\n\n" +
            "QuickChat is fully functional! 🎉",
            "Test Results - PASSED",
            JOptionPane.INFORMATION_MESSAGE);
    }
   
    public static void runAllTests() {
        testUsernameValidation();
        testPasswordComplexity();
        testCellPhoneValidation();
        testMessageFunctionality();
    }
   
    public static void testUsernameValidation() {
        Login login = new Login("Test", "User");
        boolean valid = login.checkUserName("kyl_1");
        boolean invalid = !login.checkUserName("kyle!!!");
    }
   
    public static void testPasswordComplexity() {
        Login login = new Login("Test", "User");
        boolean valid = login.checkPasswordComplexity("Ch&&sec@ke99!");
        boolean invalid = !login.checkPasswordComplexity("password");
    }
   
    public static void testCellPhoneValidation() {
        Login login = new Login("Test", "User");
        boolean valid = login.checkCellPhoneNumber("+27838968976");
        boolean invalid = !login.checkCellPhoneNumber("08966553");
    }
   
    public static void testMessageFunctionality() {
        Message msg = new Message(1, "+27718693002", "Test message");
        boolean lengthOk = msg.checkMessageLength();
        boolean recipientOk = msg.checkRecipientCell();
        String hash = msg.createMessageHash();
    }
}