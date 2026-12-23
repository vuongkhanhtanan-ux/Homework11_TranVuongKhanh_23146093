package com.example.supportchat.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessageDTO {
    private String ticketId;
    private String sender;
    private String role;
    private String content;
    private LocalDateTime sentAt;
}
