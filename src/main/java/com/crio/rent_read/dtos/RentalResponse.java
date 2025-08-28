package com.crio.rent_read.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
import com.crio.rent_read.entity.Book;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RentalResponse {
    private Long id;
    private Book book;
    private LocalDate rentedAt;
    private LocalDate returnDate;
}
