package com.example.it213_ss4.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalHandleException {

    private final ChatClient chatClient;

    public GlobalHandleException(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<String> handleConstraintViolationException(ConstraintViolationException e) {
        List<String> errors = new ArrayList<>();

        for (ConstraintViolation<?> violation : e.getConstraintViolations()) {
            errors.add(violation.getMessage());
        }

        String prompt = """
                Dưới đây là thông tin các lỗi mà người dùng nhập thiếu khi đặt phòng,
                bạn hãy format lại và trả lời khách một cách lịch sự, yêu cầu họ cung cấp thêm thông tin bị thiếu nhé:
                %s
                """.formatted(
                errors.stream()
                        .collect(Collectors.joining("\n"))
        );

        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception e) {
        // Handle JSON parse errors from AI or other exceptions
        return ResponseEntity.badRequest().body("Có lỗi xảy ra trong quá trình trích xuất thông tin. Vui lòng thử lại với câu từ rõ ràng hơn. Chi tiết lỗi: " + e.getMessage());
    }
}
