import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class login {
    private String username;
    private String password;
    private String cellPhoneNumber;
    private final String firstName;
    private final String lastName;
    
    // Constructor
    login(String firstName, String lastName  ) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;

    }
    
    // Check username format
    public boolean checkUserName(String username) {
        if (username == null) return false;
        return username.contains("_") && username.length() <= 5;
    }
    
    // Check password complexity
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecialChar = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            if (Character.isDigit(c)) hasNumber = true;
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) hasSpecialChar = true;
        }
        
        return hasCapital && hasNumber && hasSpecialChar;
    }
    
    // Check cell phone number format using regex
    public boolean checkCellPhoneNumber(String cellPhoneNumber) {
        if (cellPhoneNumber == null) return false;
        
        // Regex pattern for South African cell numbers with international code
        // Format: +27 followed by 9 digits (total 11 characters including +)
        Pattern pattern = Pattern.compile("^\\+27[0-9]{9}$");
        Matcher matcher = pattern.matcher(cellPhoneNumber);
        
        return matcher.matches();
    }
    
    // Register user with validation
    public String registerUser(String username, String password, String cellPhoneNumber) {
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (!checkCellPhoneNumber(cellPhoneNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.\nUser registered successfully.";
    }
    
    // Login user
    public boolean loginUser(String username, String password) {
        return this.username != null && 
               this.password != null && 
               this.username.equals(username) && 
               this.password.equals(password);
    }
    
    // Return login status message
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + " ," + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Getters for testing
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellPhoneNumber() { return cellPhoneNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}
