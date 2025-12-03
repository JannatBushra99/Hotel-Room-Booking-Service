package bd.edu.seu.hotelsummer.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
