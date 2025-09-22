package com.bookingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingservice.entity.BookingEntity;

public interface BookingRepository extends JpaRepository<BookingEntity, Long>{

}
