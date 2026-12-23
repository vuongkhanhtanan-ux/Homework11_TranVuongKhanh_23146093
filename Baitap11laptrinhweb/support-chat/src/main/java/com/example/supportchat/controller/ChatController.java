package com.example.supportchat.controller;

import com.example.supportchat.dto.ChatMessageDTO;
import com.example.supportchat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final ChatService chatService;

    @MessageMapping("/support/{ticketId}/send")
    public void sendMessage(@DestinationVariable String ticketId,
                            @Payload ChatMessageDTO messageDTO) {
        ChatMessageDTO savedMessage = chatService.saveMessage(ticketId, messageDTO);
        messagingTemplate.convertAndSend("/topic/support." + ticketId, savedMessage);
    }

    @GetMapping("/api/support/{ticketId}/history")
    public List<ChatMessageDTO> getHistory(@PathVariable String ticketId) {
        return chatService.getChatHistory(ticketId);
    }
}
