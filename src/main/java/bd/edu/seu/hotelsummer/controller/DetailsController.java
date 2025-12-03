package bd.edu.seu.hotelsummer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DetailsController {

    @GetMapping("/details")
    public String showRoomsPage(Model model) {
        return "details"; // Refers to details.html
    }
}
