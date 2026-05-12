package com.touristguide.controller;

import com.touristguide.model.Destination;
import com.touristguide.model.Hotel;
import com.touristguide.model.HotelBooking;
import com.touristguide.service.BookingService;
import com.touristguide.service.DestinationService;
import com.touristguide.service.HotelSearchService;
import com.touristguide.service.HotelService;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @Autowired
    private HotelSearchService hotelSearchService;

    @Autowired
    private DestinationService destinationService;

    @Autowired
    private BookingService bookingService;

    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {

        List<Hotel> hotels =
                hotelService.getAllHotels();

        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Hotel>> filterHotels(
            @RequestParam(required = false) Integer rating,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {

        List<Hotel> hotels =
                hotelService.filterHotels(
                        rating,
                        minPrice,
                        maxPrice
                );

        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/filter/price")
    public ResponseEntity<List<Hotel>> filterByPrice(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {

        List<Hotel> hotels =
                hotelService.getHotelsByPriceRange(
                        minPrice,
                        maxPrice
                );

        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/my-bookings")
    public ResponseEntity<?> myBookings(
            HttpSession session) {

        Integer userId =
                (Integer) session.getAttribute("userId");

        if (userId == null) {

            return ResponseEntity
                    .status(401)
                    .body("User not logged in");
        }

        return ResponseEntity.ok(
                bookingService.getBookingsByUser(userId)
        );
    }

    @PostMapping("/booking/{bookingId}/cancel")
    public ResponseEntity<?> cancelBooking(
            @PathVariable Integer bookingId,
            HttpSession session) {

        Integer userId =
                (Integer) session.getAttribute("userId");

        if (userId == null) {

            return ResponseEntity
                    .status(401)
                    .body("User not logged in");
        }

        bookingService.cancelBooking(bookingId);

        Map<String, Object> response =
                new HashMap<>();

        response.put("success", true);
        response.put("message", "Booking cancelled successfully");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/destination/{destinationId}")
    public ResponseEntity<?> getHotelsByDestination(
            @PathVariable Integer destinationId) {

        Destination destination =
                destinationService.getDestinationById(destinationId);

        if (destination == null) {
            return ResponseEntity.notFound().build();
        }

        List<Map<String, Object>> realHotels =
                hotelSearchService.searchHotels(
                        destination.getDestinationName()
                );

        Map<String, Object> response =
                new HashMap<>();

        response.put("destination", destination);
        response.put("realHotels", realHotels);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getHotelDetail(
            @PathVariable Integer id) {

        Hotel hotel =
                hotelService.getHotelById(id);

        if (hotel == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(hotel);
    }

    @GetMapping("/{id}/book")
    public ResponseEntity<?> showBookingForm(
            @PathVariable Integer id,
            HttpSession session) {

        Integer userId =
                (Integer) session.getAttribute("userId");

        if (userId == null) {

            return ResponseEntity
                    .status(401)
                    .body("User not logged in");
        }

        Hotel hotel =
                hotelService.getHotelById(id);

        if (hotel == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(hotel);
    }

    @PostMapping("/{id}/book")
    public ResponseEntity<?> processBooking(
            @PathVariable Integer id,
            @RequestParam String guestName,
            @RequestParam String guestEmail,
            @RequestParam String guestPhone,
            @RequestParam String checkInDate,
            @RequestParam String checkOutDate,
            @RequestParam Integer numGuests,
            @RequestParam Integer numRooms,
            @RequestParam(required = false) String specialRequests,
            HttpSession session) {

        Integer userId =
                (Integer) session.getAttribute("userId");

        if (userId == null) {

            return ResponseEntity
                    .status(401)
                    .body("User not logged in");
        }

        try {

            SimpleDateFormat sdf =
                    new SimpleDateFormat("yyyy-MM-dd");

            HotelBooking booking =
                    bookingService.createBooking(
                            id,
                            guestName,
                            guestEmail,
                            guestPhone,
                            sdf.parse(checkInDate),
                            sdf.parse(checkOutDate),
                            numGuests,
                            numRooms,
                            specialRequests,
                            userId
                    );

            return ResponseEntity.ok(booking);

        } catch (Exception e) {

            Map<String, Object> response =
                    new HashMap<>();

            response.put("success", false);
            response.put("message", "Booking failed");
            response.put("error", e.getMessage());

            return ResponseEntity.badRequest().body(response);
        }
    }
}