package com.bookingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingservice.entity.BookingDateEntity;

public interface BookingDateRepository extends JpaRepository<BookingDateEntity, Long> {

}
