package com.bookingservice.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name="booking_date")
public class BookingDateEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private LocalDate date;
	
	@ManyToOne
	@JoinColumn(name="booking_id")
	private BookingEntity bookings;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public BookingEntity getBookings() {
		return bookings;
	}

	public void setBookings(BookingEntity bookings) {
		this.bookings = bookings;
	}
	
	
	
}
