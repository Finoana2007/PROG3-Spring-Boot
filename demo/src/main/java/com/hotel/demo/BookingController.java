package com.hotel;

import com.example.hotelbooking.model.Booking;
import com.example.hotelbooking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // 5-a GET /booking
    @GetMapping
    public List<Booking> getBookings() {
        return bookingService.getAllBookings();
    }

    // 5-b POST /booking
    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking booking) {

        // 5-d BONUS : vérifier numéro chambre
        if (booking.getRoomNumber() < 1 || booking.getRoomNumber() > 9) {
            return ResponseEntity
                    .badRequest()
                    .body("Room number must be between 1 and 9");
        }

        // 5-c vérifier disponibilité
        boolean available = bookingService.isRoomAvailable(
                booking.getRoomNumber(),
                booking.getBookingDate().toString()
        );

        if (!available) {
            return ResponseEntity
                    .status(409)
                    .body("Room already booked for this date");
        }

        bookingService.addBooking(booking);

        return ResponseEntity.ok(bookingService.getAllBookings());
    }
}