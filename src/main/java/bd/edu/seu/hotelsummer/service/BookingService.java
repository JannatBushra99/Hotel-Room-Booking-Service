package bd.edu.seu.hotelsummer.service;

import bd.edu.seu.hotelsummer.model.Booking;
import bd.edu.seu.hotelsummer.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    //  Booking Save Method with Error Handling
    public Booking save(Booking booking) {
        try {
            return bookingRepository.save(booking);
        } catch (Exception e) {
            throw new RuntimeException("Error saving booking: " + e.getMessage());
        }
    }


    public List<Booking> getAll() {
        return (List<Booking>) bookingRepository.findAll();
    }
}
