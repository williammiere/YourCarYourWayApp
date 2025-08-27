package yourcaryourapp.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import yourcaryourapp.api.dto.CreateMessageDTO;
import yourcaryourapp.api.dto.MessageDTO;
import yourcaryourapp.api.model.MessageEntity;
import yourcaryourapp.api.service.MessageService;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final MessageService messageService;

    /** Envoie un nouveau message */
    @PostMapping("/send")
    public ResponseEntity<MessageDTO> sendMessage(@RequestBody CreateMessageDTO createMessageDTO) {
        MessageEntity message = messageService.createMessage(
            createMessageDTO.getSenderId(),
            createMessageDTO.getReceiverId(),
            createMessageDTO.getContent()
        );
        
        MessageDTO messageDTO = convertToDTO(message);
        return ResponseEntity.ok(messageDTO);
    }

    /** Récupère la conversation entre deux utilisateurs */
    @GetMapping("/conversation")
    public ResponseEntity<List<MessageDTO>> getConversation(
            @RequestParam int userId1, 
            @RequestParam int userId2) {
        
        List<MessageEntity> messages = messageService.getConversation(userId1, userId2);
        List<MessageDTO> messageDTOs = messages.stream()
            .map(this::convertToDTO)
            .toList();
        
        return ResponseEntity.ok(messageDTOs);
    }

    /** Récupère tous les messages (pour simplifier la POC) */
    @GetMapping("/messages")
    public ResponseEntity<List<MessageDTO>> getAllMessages() {
        List<MessageEntity> messages = messageService.getAllMessages();
        List<MessageDTO> messageDTOs = messages.stream()
            .map(this::convertToDTO)
            .toList();
        
        return ResponseEntity.ok(messageDTOs);
    }

    private MessageDTO convertToDTO(MessageEntity message) {
        MessageDTO dto = new MessageDTO();
        dto.setId(message.getId());
        dto.setSenderName(message.getSender().getName());
        dto.setReceiverName(message.getReceiver().getName());
        dto.setContent(message.getContent());
        dto.setCreatedAt(message.getCreatedAt());
        return dto;
    }
}