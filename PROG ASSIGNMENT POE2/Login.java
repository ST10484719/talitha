import java.util.regex.Pattern;
import java.util.regex.Matcher;
import javax.swing.JOptionPane;

public class Login {
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;
    
    public Login(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    public boolean checkUserName(String username) {
        if (username == null) return false;
        return username.contains("_") && username.length() <= 5;
    }
    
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
    
    public boolean checkCellPhoneNumber(String cellPhoneNumber) {
        if (cellPhoneNumber == null) return false;
        Pattern pattern = Pattern.compile("^\\+27[0-9]{9}$");
        Matcher matcher = pattern.matcher(cellPhoneNumber);
        return matcher.matches();
    }
    
    public String registerUser(String username, String password, String cellPhoneNumber) {
        if (!checkUserName(username)) {
            JOptionPane.showMessageDialog(null, 
                "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE);
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        if (!checkPasswordComplexity(password)) {
            JOptionPane.showMessageDialog(null,
                "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE);
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (!checkCellPhoneNumber(cellPhoneNumber)) {
            JOptionPane.showMessageDialog(null,
                "Cell phone number incorrectly formatted or does not contain international code.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE);
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        
        JOptionPane.showMessageDialog(null,
            "User registered successfully!",
            "Registration Successful",
            JOptionPane.INFORMATION_MESSAGE);
        
        return "User registered successfully";
    }
    
    public boolean loginUser(String username, String password) {
        return this.username != null && 
               this.password != null && 
               this.username.equals(username) && 
               this.password.equals(password);
    }
    
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            String welcomeMessage = "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
            JOptionPane.showMessageDialog(null,
                welcomeMessage,
                "Login Successful",
                JOptionPane.INFORMATION_MESSAGE);
            return welcomeMessage;
        } else {
            JOptionPane.showMessageDialog(null,
                "Username or password incorrect, please try again.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE);
            return "Username or password incorrect, please try again.";
        }
    }
    
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellPhoneNumber() { return cellPhoneNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}