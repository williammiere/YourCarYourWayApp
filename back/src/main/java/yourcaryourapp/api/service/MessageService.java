package yourcaryourapp.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import yourcaryourapp.api.model.MessageEntity;
import yourcaryourapp.api.model.User;
import yourcaryourapp.api.repository.MessageRepository;

@Service
@RequiredArgsConstructor
public class MessageService {

  private final MessageRepository messageRepository;
  private final UserService userService;

  public MessageEntity createMessage(int senderId, int receiverId, String content) {
    User sender = userService.findById(senderId);
    User receiver = userService.findById(receiverId);

    MessageEntity message = new MessageEntity(sender, receiver, content);
    return messageRepository.save(message);
  }

  public List<MessageEntity> getConversation(int userId1, int userId2) {
    User user1 = userService.findById(userId1);
    User user2 = userService.findById(userId2);
    
    return messageRepository.findBySenderAndReceiverOrReceiverAndSenderOrderByCreatedAtAsc(
        user1, user2, user2, user1);
  }

  public List<MessageEntity> getAllMessages() {
    return messageRepository.findAllByOrderByCreatedAtAsc();
  }

  public MessageEntity saveMessage(MessageEntity message) {
    return messageRepository.save(message);
  }
}