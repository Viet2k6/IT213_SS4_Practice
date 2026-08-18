package com.example.it213_ss4.controller;

import com.example.it213_ss4.model.dto.request.BookingRequestDTO;
import com.example.it213_ss4.model.dto.request.ChatRequest;
import com.example.it213_ss4.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/extract")
    public ResponseEntity<String> extractAndCreateBooking(@RequestBody ChatRequest chatRequest) {
        BookingRequestDTO extractedDto = bookingService.extractBookingInfo(chatRequest.getMessage());
        String result = bookingService.createBooking(extractedDto);
        return ResponseEntity.ok(result);
    }
}
