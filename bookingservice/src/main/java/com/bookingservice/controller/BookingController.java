package com.bookingservice.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookingservice.client.PropertyClient;
import com.bookingservice.dto.APIResponse;
import com.bookingservice.dto.BookingDto;
import com.bookingservice.dto.PropertyDto;
import com.bookingservice.dto.RoomAvailibilityDto;
import com.bookingservice.dto.RoomsDto;
import com.bookingservice.entity.BookingDateEntity;
import com.bookingservice.entity.BookingEntity;
import com.bookingservice.repository.BookingDateRepository;
import com.bookingservice.repository.BookingRepository;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {
	
		  private final PropertyClient propertyClient;
		    private final BookingRepository bookingRepository;
		    private final BookingDateRepository bookingDateRepository;
		 

		    // Use constructor injection for all dependencies
		    public BookingController(PropertyClient propertyClient, 
		                             BookingRepository bookingRepository,
		                             BookingDateRepository bookingDateRepository ) {
		        this.propertyClient = propertyClient;
		        this.bookingRepository = bookingRepository;
		        this.bookingDateRepository = bookingDateRepository;
		    }
   
		
		@PostMapping("/add-to-cart")
		public APIResponse<List<String>> cart(@RequestBody BookingDto bookingDto) {
			
		APIResponse<List<String>> response = new APIResponse<>();
			
		List<String> apiResponse =new ArrayList<>();
		
		APIResponse<PropertyDto> propertyResponse = propertyClient.getPropertyById(bookingDto.getPropertyId());
			
		APIResponse<RoomsDto> roomResponse = propertyClient.getRoomTypeById(bookingDto.getRoomId());
		
		
		APIResponse<List<RoomAvailibilityDto>> avalibilityResponse = propertyClient.getAvailableRoomsByRoomId(bookingDto.getRoomId());
		List<RoomAvailibilityDto> avalRooms = avalibilityResponse.getData();
		
		
		for(LocalDate date :bookingDto.getDate()) {
			boolean isAvaliable = false;
			for( RoomAvailibilityDto roomsDto : avalRooms ) {
				if(roomsDto.getAvailableDate().equals(date) && roomsDto.getAvailableCount() > 0 ) {
					isAvaliable=true;
					break;
				}
				
			}
		System.out.println("date"+ date +"avalable "+ isAvaliable);
			
			if(!isAvaliable) {
				apiResponse.add("room are not avaliable");
				response.setMessage("sold out");
				response.setStatus(500);
				response.setData(apiResponse);
				return response;
				
				}
			}
		BookingEntity bookings = new BookingEntity();
		bookings.setName(bookingDto.getName());
		bookings.setEmail(bookingDto.getEmail());
		bookings.setMobile(bookingDto.getMobile());
		bookings.setPropertyName(propertyResponse.getData().getName());
		bookings.setStatus("pending");
		
		BookingEntity savedBooking = bookingRepository.save(bookings);
		
		for(LocalDate date: bookingDto.getDate()) {
			BookingDateEntity  bookingDate = new BookingDateEntity();
			bookingDate.setDate(date);
			bookingDate.setBookings(savedBooking);
			bookingDateRepository.save(bookingDate);
		}
		
		 return null ;
		}
		
		@PutMapping("/update-status-booking")
		 public boolean updateBooking(@RequestParam Long id) {
			 Optional<BookingEntity> opBooking = bookingRepository.findById(id);
			 if(opBooking.isPresent()) {
				 BookingEntity boo = opBooking.get();
				 boo.setStatus(" Confirmed ");
				 BookingEntity saveBooking = bookingRepository.save(boo);
			 if(saveBooking!=null) {
				 return true;
			 }
			 
			 }
			return false; 
}
}
			

