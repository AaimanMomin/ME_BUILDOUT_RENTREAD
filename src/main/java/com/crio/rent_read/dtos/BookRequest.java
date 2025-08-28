package com.crio.rent_read.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class BookRequest {
    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Author is required")
    private String author;

    @NotNull(message = "Genre is required")
    private Genre genre;

    // Default availability = AVAILABLE
    private AvailabilityStatus availabilityStatus = AvailabilityStatus.AVAILABLE;
}
