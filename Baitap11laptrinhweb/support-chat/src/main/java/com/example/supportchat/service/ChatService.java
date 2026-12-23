package com.example.supportchat.service;

import com.example.supportchat.dto.ChatMessageDTO;
import java.util.List;

public interface ChatService {
    ChatMessageDTO saveMessage(String ticketId, ChatMessageDTO messageDTO);
    List<ChatMessageDTO> getChatHistory(String ticketId);
}
