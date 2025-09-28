package com.MovieBookingApplication.controller;

import com.MovieBookingApplication.Dto.BookingDTO;
import com.MovieBookingApplication.Entity.Booking;
import com.MovieBookingApplication.Entity.BookingStatus;
import com.MovieBookingApplication.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/createbooking")
    public ResponseEntity<Booking>createBooking(@RequestBody BookingDTO bookingDTO){
        return ResponseEntity.ok(bookingService.createBooking(bookingDTO));
    }

    @GetMapping("/getuserbookings/{id}")
    public ResponseEntity<List<Booking>>getUserBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getUserBookings(id));
    }
    @GetMapping("/getshowbookings/{id}")
    public ResponseEntity<List<Booking>>getShowBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getShowBooking(id));
    }

    @PutMapping("/{id}/confirm")
    public ResponseEntity<Booking>confirmBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.conformBooking(id));
    }
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Booking>cancelBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }
    @GetMapping("/getbookingsbystatus/{bookingStatus}")
    public ResponseEntity<List<Booking>> getBookingsByStatus(@PathVariable BookingStatus bookingStatus){
        return ResponseEntity.ok(bookingService.getBookingsByStatus(bookingStatus));
    }
}
