package com.example.supportchat.service.impl;

import com.example.supportchat.dto.ChatMessageDTO;
import com.example.supportchat.entity.ChatMessageEntity;
import com.example.supportchat.repository.ChatMessageRepository;
import com.example.supportchat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatMessageRepository repository;

    @Override
    public ChatMessageDTO saveMessage(String ticketId, ChatMessageDTO dto) {
        if (dto.getContent() == null || dto.getContent().trim().isEmpty()) {
            throw new IllegalArgumentException("Nội dung tin nhắn không được để trống");
        }

        ChatMessageEntity entity = ChatMessageEntity.builder()
                .ticketId(ticketId)
                .sender(dto.getSender())
                .role(dto.getRole())
                .content(dto.getContent().trim())
                .sentAt(LocalDateTime.now())
                .build();

        ChatMessageEntity saved = repository.save(entity);
        return mapToDTO(saved);
    }

    @Override
    public List<ChatMessageDTO> getChatHistory(String ticketId) {
        return repository.findByTicketIdOrderBySentAtAsc(ticketId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private ChatMessageDTO mapToDTO(ChatMessageEntity entity) {
        return ChatMessageDTO.builder()
                .ticketId(entity.getTicketId())
                .sender(entity.getSender())
                .role(entity.getRole())
                .content(entity.getContent())
                .sentAt(entity.getSentAt())
                .build();
    }
}

