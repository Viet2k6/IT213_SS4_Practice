package com.example.it213_ss4.model.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookingRequestDTO {
    @NotBlank(message = "Tên khách hàng/khu vực không được trống")
    private String customerName;

    @NotNull(message = "Số người lớn đi cùng không được trống")
    @Min(value = 1, message = "Số người đi cùng ít nhất là 1")
    private Integer numberOfPeople;

    @NotNull(message = "Thời gian nhận phòng không được trống")
    @FutureOrPresent(message = "Thời gian nhận phòng phải ở hiện tại hoặc tương lai")
    private LocalDateTime checkInDate;

    @NotNull(message = "Thời gian trả phòng không được trống")
    @FutureOrPresent(message = "Thời gian trả phòng phải ở hiện tại hoặc tương lai")
    private LocalDateTime checkOutDate;

    @NotNull(message = "Ngân sách không được để trống")
    @Min(value = 1000000, message = "Ngân sách tối thiểu cần 1 triệu")
    private double budget;
}
