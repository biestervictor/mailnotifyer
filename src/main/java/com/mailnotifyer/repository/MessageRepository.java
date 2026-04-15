package com.mailnotifyer.repository;

import com.mailnotifyer.model.Message;
import com.mailnotifyer.model.MessageStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends MongoRepository<Message, String> {
    List<Message> findByStatusOrderByCreatedAtDesc(MessageStatus status);
    List<Message> findAllByOrderByCreatedAtDesc();
}
