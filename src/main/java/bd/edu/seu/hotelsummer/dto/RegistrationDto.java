package bd.edu.seu.hotelsummer.dto;

public class RegistrationDto {
    private String userName;
    private int phoneNumber;
    private String email;
    private String password;

    public String getUserName() {
        return userName;
    }

    public RegistrationDto() {
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
