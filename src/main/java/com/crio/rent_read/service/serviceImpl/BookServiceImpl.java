package com.crio.rent_read.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.stream.Collectors;
import com.crio.rent_read.dtos.BookRequest;
import com.crio.rent_read.dtos.BookResponse;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.enums.AvailabilityStatus;
import com.crio.rent_read.repository.BookRepository;
import com.crio.rent_read.service.BookService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService{

    private final BookRepository bookRepository;

    @Override
    public BookResponse createBook(BookRequest bookRequest) {
        // TODO Auto-generated method stub
        Book book = Book.builder()
        .title(bookRequest.getTitle())
        .author(bookRequest.getAuthor())
        .genre(bookRequest.getGenre())
        .availabilityStatus(AvailabilityStatus.AVAILABLE)
        .build();

        return mapToResponse(bookRepository.save(book));
    }

    @Override
    public void deleteBook(Long id) {
        // TODO Auto-generated method stub
        Book book = bookRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Book not found"));
        bookRepository.delete(book);
    }

    @Override
    public BookResponse updateBook(Long id, BookRequest bookRequest) {
        // TODO Auto-generated method stub
        Book book = bookRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(bookRequest.getTitle());
        book.setAuthor(bookRequest.getAuthor());
        book.setGenre(bookRequest.getGenre());
        book.setAvailabilityStatus(bookRequest.getAvailabilityStatus());

        return mapToResponse(bookRepository.save(book));
    }

    @Override
    public List<BookResponse> getAllBooks() {
        // TODO Auto-generated method stub 
        return bookRepository.findAll().stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    private BookResponse mapToResponse(Book book){
        return BookResponse.builder()
            .id(book.getId())
            .title(book.getTitle())
            .author(book.getAuthor())
            .genre(book.getGenre())
            .availabilityStatus(book.getAvailabilityStatus())
            .build();
    }
    
}
