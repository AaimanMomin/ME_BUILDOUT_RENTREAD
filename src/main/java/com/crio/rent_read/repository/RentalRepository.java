package com.crio.rent_read.repository;

import java.util.List;
import com.crio.rent_read.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RentalRepository extends JpaRepository<Rental, Long>{
    @Query("select r from Rental r where r.user.id=:userId and r.returnDate is null")
    List<Rental> findActiveByUserId(Long userId);

    boolean existsByBookIdAndReturnDateIsNull(Long bookId);

    @Query("select count(*) from Rental r where r.user.id=:userId and r.returnDate is null")
    long countByUserIdAndReturnDateIsNull(Long userId);
}
