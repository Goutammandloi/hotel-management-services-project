package com.paymentservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="BOOKINGSERVICE", path = "/api/v1/booking")
public interface BookingClient {
	@PutMapping("/update-status-booking")
	 public boolean updateBooking(@RequestParam Long id);
}
