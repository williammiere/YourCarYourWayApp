package yourcaryourapp.api.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import yourcaryourapp.api.model.MessageEntity;
import yourcaryourapp.api.model.User;

@Repository
public interface MessageRepository extends CrudRepository<MessageEntity, Long> {
    
    List<MessageEntity> findBySenderAndReceiverOrReceiverAndSenderOrderByCreatedAtAsc(
        User sender1, User receiver1, User sender2, User receiver2);
    
    List<MessageEntity> findAllByOrderByCreatedAtAsc();
}
