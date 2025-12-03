package bd.edu.seu.hotelsummer.controller;

import bd.edu.seu.hotelsummer.dto.LoginDto;
import bd.edu.seu.hotelsummer.model.User;
import bd.edu.seu.hotelsummer.service.EmailService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("dto", new LoginDto());
        return "login"; // Refers to login.html
    }

    @PostMapping("/login")
    public String handleLogin(@ModelAttribute LoginDto dto, Model model){
        System.err.println(dto.getUserName());
        System.err.println(dto.getPassword());




       // if ("admin".equals(username) && "password123".equals(password)) {
         //   return "redirect:/home";
        //}

        model.addAttribute("dto", new LoginDto());
        return "home";
    }
} 