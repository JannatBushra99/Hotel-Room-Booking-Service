package bd.edu.seu.hotelsummer.controller;

import bd.edu.seu.hotelsummer.dto.LoginDto;
import bd.edu.seu.hotelsummer.dto.RegistrationDto;
import bd.edu.seu.hotelsummer.model.Name;
import bd.edu.seu.hotelsummer.model.User;
import bd.edu.seu.hotelsummer.model.UserType;
import bd.edu.seu.hotelsummer.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegistrationController {
    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegistrationPage(Model model) {

        model.addAttribute("dto", new RegistrationDto());
        return "register"; // Refers to register.html
    }

    @PostMapping("/register")
    public String handleRegistration(@ModelAttribute RegistrationDto dto, Model model){
        User user = new User();
        user.setUserName(new Name(dto.getUserName()));
        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setPassword(dto.getPassword());
        user.setUserType(UserType.USER);

        userService.save(user);

        // Here, you can add logic to save user data to the database

        model.addAttribute("dto", new RegistrationDto());
        return "register";
    }
}