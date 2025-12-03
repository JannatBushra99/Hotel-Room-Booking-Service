package bd.edu.seu.hotelsummer.controller;

import bd.edu.seu.hotelsummer.dto.RoomDto;
import bd.edu.seu.hotelsummer.model.Booking;
import bd.edu.seu.hotelsummer.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RoomController {
    private final BookingService bookingService;

    public RoomController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/rooms")
    public String showRoomsPage(Model model) {
        model.addAttribute("dto", new RoomDto());
        return "room"; // Refers to room.html
    }

    @PostMapping("/rooms")
    public String handlingRoom(@ModelAttribute RoomDto dto, Model model) {
        Booking booking = new Booking();
        booking.setCheckIn(dto.getCheckIn());
        booking.setCheckOut(dto.getCheckOut());
        booking.setAdults(dto.getAdults());
        booking.setChildren(dto.getChildren());
        booking.setRoomType(dto.getRoomType());

        bookingService.save(booking);

        model.addAttribute("dto", new RoomDto());
        return "room";
    }
}
