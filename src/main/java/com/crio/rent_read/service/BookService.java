package com.crio.rent_read.service;

import java.util.List;
import com.crio.rent_read.dtos.BookRequest;
import com.crio.rent_read.dtos.BookResponse;

public interface BookService {
    BookResponse createBook(BookRequest bookRequest);
    void deleteBook(Long id);
    BookResponse updateBook(Long id,BookRequest bookRequest);
    List<BookResponse> getAllBooks();      //optional
}
