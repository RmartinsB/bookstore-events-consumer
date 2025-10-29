package com.martins.repository;

import com.martins.entity.BookStoreEvent;
import org.springframework.data.repository.CrudRepository;

public interface BookStoreEventRepository extends CrudRepository<BookStoreEvent, Integer> {
}
