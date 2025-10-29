package com.martins.entity;


import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
public class BookStoreEvent {

    @Id
    @GeneratedValue
    private Integer bookStoreEventId;

    @Enumerated(EnumType.STRING)
    private BookStoreEventType bookStoreEventType;

    @OneToOne(mappedBy = "bookStoreEvent", cascade = {CascadeType.ALL})
    @ToString.Exclude
    private Book book;
}
