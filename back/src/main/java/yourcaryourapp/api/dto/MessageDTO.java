package yourcaryourapp.api.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class MessageDTO {
  private Long id;
  private String senderName;
  private String receiverName;
  private String content;
  private LocalDateTime createdAt;
}
