package com.crio.rent_read.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.crio.rent_read.enums.AvailabilityStatus;
import com.crio.rent_read.enums.Genre;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private Genre genre;
    private AvailabilityStatus availabilityStatus;
}
