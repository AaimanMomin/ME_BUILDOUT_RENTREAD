package com.crio.rent_read.service;

import lombok.RequiredArgsConstructor;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import com.crio.rent_read.dtos.RentalResponse;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.entity.Rental;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.enums.AvailabilityStatus;
import com.crio.rent_read.repository.BookRepository;
import com.crio.rent_read.repository.RentalRepository;
import com.crio.rent_read.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public RentalResponse rentBook(Long userId,Long bookId){
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));

        if(book.getAvailabilityStatus() == AvailabilityStatus.NOT_AVAILABLE)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book is not available for rent");

        long activeRentals = rentalRepository.countByUserIdAndReturnDateIsNull(userId);
        if(activeRentals >= 2)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                 "User has already reached maximum book rental limit!");
        Rental rental = Rental.builder()
                                .user(user)
                                .book(book)
                                .rentedDate(LocalDate.now())
                                .build();
        
        book.setAvailabilityStatus(AvailabilityStatus.NOT_AVAILABLE);
        bookRepository.save(book);

        Rental savedRental = rentalRepository.save(rental);
        return toDto(savedRental);
    }

    public List<RentalResponse> getActiveRentals(Long userId){
        List<Rental> rentals = rentalRepository.findActiveByUserId(userId);
        return rentals.stream().map(this::toDto).collect(Collectors.toList());

    }

    public void returnBook(Long rentalId) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rental not found"));

        if (rental.getReturnDate() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Book already returned");
        }

        rental.setReturnDate(LocalDate.now());
        rentalRepository.save(rental);

        Book book = rental.getBook();
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        bookRepository.save(book);
    }

    private RentalResponse toDto(Rental rental) {
        return RentalResponse.builder()
                .id(rental.getId())
                .book(rental.getBook())
                .rentedAt(rental.getRentedDate())
                .returnDate(rental.getReturnDate())
                .build();
    }
    
}
