package bd.edu.seu.hotelsummer.controller;

import bd.edu.seu.hotelsummer.model.Booking;
import bd.edu.seu.hotelsummer.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AdminController {

    private final BookingService bookingService;

    public AdminController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/admin")
    public String showAdminDashboard(Model model) {
        List<Booking> bookingList = bookingService.getAll();



        model.addAttribute("bookingList", bookingList);
        return "admin"; // Refers to admin.html
    }
}
