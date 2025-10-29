package com.martins.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.martins.service.BookStoreEventsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BookStoreEventsConsumer {
    @Autowired
    BookStoreEventsService bookStoreEventsService;

    @KafkaListener(topics = {"bookstore-events"}, groupId = "bookstore-events-listener-group")
    public void onMessage(ConsumerRecord<Integer, String> consumerRecord) throws JsonProcessingException {
        log.info("[BookStoreEventsConsumer] [ConsumerRecord] : {}", consumerRecord);
        bookStoreEventsService.processBookStoreEvent(consumerRecord);
    }
}
