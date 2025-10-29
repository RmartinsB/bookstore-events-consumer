package com.martins.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.martins.entity.BookStoreEvent;
import com.martins.repository.BookStoreEventRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
public class BookStoreEventsService {

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    private BookStoreEventRepository bookStoreEventRepository;

    public void processBookStoreEvent(ConsumerRecord<Integer, String> consumerRecord) throws JsonProcessingException {
        BookStoreEvent bookStoreEvent = objectMapper.readValue(consumerRecord.value(), BookStoreEvent.class);
        log.info("[BookStoreEventsService] [bookStoreEvent] : {} ", bookStoreEvent);

        switch (bookStoreEvent.getBookStoreEventType()) {
            case NEW:
                save(bookStoreEvent);
                break;
            case UPDATE:
                validate(bookStoreEvent);
                save(bookStoreEvent);
                break;
            default:
                log.info("BookStoreEventType is invalid");
        }
    }

    private void validate(BookStoreEvent bookStoreEvent) {
        if(bookStoreEvent.getBookStoreEventId() == null){
            throw new IllegalArgumentException("BookStoreEvent is missing");
        }
        Optional<BookStoreEvent> bookStoreEventOptional = bookStoreEventRepository.findById(bookStoreEvent.getBookStoreEventId());
        if(!bookStoreEventOptional.isPresent()){
            throw new IllegalArgumentException("Not a valid BookStoreEvent");
        }
        log.info("Validation is successful for the BookStoreEvent: {}", bookStoreEventOptional.get());
    }

    private void save(BookStoreEvent bookStoreEvent) {
        bookStoreEvent.getBook().setBookStoreEvent(bookStoreEvent);
        bookStoreEventRepository.save(bookStoreEvent);
        log.info("Persisted the BookStoreEvent Successfully: {} ",bookStoreEvent);
    }
}
