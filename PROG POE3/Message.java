import java.util.Random;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import javax.swing.JOptionPane;

public class Message {
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;
    private boolean sent;
    private boolean stored;
    private boolean disregarded;
   
    public Message(int messageNumber, String recipient, String message) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
        this.sent = false;
        this.stored = false;
        this.disregarded = false;
    }
   
    private String generateMessageID() {
        Random random = new Random();
        long id = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }
   
    public boolean checkMessageID() {
        return messageID != null && messageID.length() == 10;
    }
   
    public boolean checkRecipientCell() {
        if (recipient == null) return false;
        Pattern pattern = Pattern.compile("^\\+27[0-9]{9}$");
        Matcher matcher = pattern.matcher(recipient);
        return matcher.matches();
    }
   
    public String createMessageHash() {
        String firstTwoDigits = messageID.length() >= 2 ? messageID.substring(0, 2) : messageID;
       
        String[] words = message.split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
       
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");
       
        return (firstTwoDigits + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }
   
    public boolean checkMessageLength() {
        return message != null && message.length() <= 250;
    }
   
    public String getMessageLengthMessage() {
        if (checkMessageLength()) {
            return "Message ready to send.";
        } else {
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess + ", please reduce size.";
        }
    }
   
    public String getRecipientValidationMessage() {
        if (checkRecipientCell()) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
   
    public String sentMessage(int option) {
        switch (option) {
            case 1:
                this.sent = true;
                this.stored = false;
                this.disregarded = false;
                return "Message successfully sent.";
            case 2:
                this.sent = false;
                this.stored = false;
                this.disregarded = true;
                return "Message disregarded.";
            case 3:
                this.sent = false;
                this.stored = true;
                this.disregarded = false;
                return "Message stored.";
            default:
                return "Invalid option selected.";
        }
    }
   
    public void showMessagePreview() {
        String preview = "=== MESSAGE PREVIEW ===\n\n" +
                        "Message ID: " + messageID + "\n" +
                        "To: " + recipient + "\n" +
                        "Message: " + message + "\n" +
                        "Hash: " + messageHash + "\n\n" +
                        "Length: " + message.length() + "/250 characters";
       
        JOptionPane.showMessageDialog(null,
            preview,
            "Message Preview",
            JOptionPane.INFORMATION_MESSAGE);
    }
   
    public String getMessageID() { return messageID; }
    public int getMessageNumber() { return messageNumber; }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public String getMessageHash() { return messageHash; }
    public boolean isSent() { return sent; }
    public boolean isStored() { return stored; }
    public boolean isDisregarded() { return disregarded; }
}