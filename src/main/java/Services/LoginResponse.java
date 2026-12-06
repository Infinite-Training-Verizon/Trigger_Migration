package Services;

public class LoginResponse {

    private String email;
    private String message;
    private boolean success;

    // Default constructor
    public LoginResponse() {
    }

    // Parameterized constructor
    public LoginResponse(String email, String message, boolean success) {
        this.email = email;
        this.message = message;
        this.success = success;
    }

    // Getters
    public String getEmail() {
        return email;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return success;
    }

    // Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}