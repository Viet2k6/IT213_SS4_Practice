package com.example.it213_ss4.service;

import com.example.it213_ss4.model.dto.request.BookingRequestDTO;
import com.example.it213_ss4.model.entity.Booking;
import com.example.it213_ss4.repository.BookingRepository;
import jakarta.validation.Valid;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import java.time.LocalDateTime;

@Service
@Validated
public class BookingService {
    private final BookingRepository bookingRepository;
    private final ChatClient chatClient;

    public BookingService(BookingRepository bookingRepository, ChatClient.Builder chatClientBuilder) {
        this.bookingRepository = bookingRepository;
        this.chatClient = chatClientBuilder.build();
    }

    public BookingRequestDTO extractBookingInfo(String message) {
        BeanOutputConverter<BookingRequestDTO> converter = new BeanOutputConverter<>(BookingRequestDTO.class);
        String format = converter.getFormat();

        String template = """
                Bạn là một chuyên gia phân tích dữ liệu đặt phòng.
                Hãy trích xuất thông tin đặt phòng từ văn bản dưới đây và định dạng theo JSON.
                Nếu không có giờ cụ thể, hãy lấy mặc định giờ nhận phòng là 14:00 và giờ trả phòng là 12:00 của ngày được nhắc đến.
                
                Nội dung hội thoại: {message}
                
                {format}
                """;

        PromptTemplate promptTemplate = new PromptTemplate(template);
        promptTemplate.add("message", message);
        promptTemplate.add("format", format);

        String response = chatClient.prompt(promptTemplate.create())
                .call()
                .content();

        return converter.convert(response);
    }

    public String createBooking(@Valid BookingRequestDTO bookingRequestDTO) {
        try {
            Booking booking = Booking
                    .builder()
                    .customerName(bookingRequestDTO.getCustomerName())
                    .budget(bookingRequestDTO.getBudget())
                    .checkInDate(bookingRequestDTO.getCheckInDate())
                    .checkOutDate(bookingRequestDTO.getCheckOutDate())
                    .numberOfPeople(bookingRequestDTO.getNumberOfPeople())
                    .createdDate(LocalDateTime.now())
                    .build();
            bookingRepository.save(booking);
            return "Đặt phòng thành công";
        } catch (Exception e) {
            return e.getMessage(); // Catching exception here might suppress validation exception from GlobalHandleException.
        }
    }
}
