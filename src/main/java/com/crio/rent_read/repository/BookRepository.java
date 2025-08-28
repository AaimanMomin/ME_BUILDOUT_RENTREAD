package com.crio.rent_read.repository;

import java.util.List;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.enums.AvailabilityStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAvailabilityStatus(AvailabilityStatus status);
}
