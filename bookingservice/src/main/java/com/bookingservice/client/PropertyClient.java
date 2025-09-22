package com.bookingservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bookingservice.dto.APIResponse;
import com.bookingservice.dto.PropertyDto;
import com.bookingservice.dto.RoomAvailibilityDto;
import com.bookingservice.dto.RoomsDto;

@FeignClient(name="PROPERTYSERVICE", path = "/api/v1/property")
public interface PropertyClient {

	@GetMapping("/property-id")
	public APIResponse<PropertyDto> getPropertyById(@RequestParam Long id);
	
	@GetMapping("/room-id")
	public APIResponse<RoomsDto> getRoomTypeById(@RequestParam long id);
	
	@GetMapping("/room-available-room-id")
    public APIResponse<List<RoomAvailibilityDto>> getAvailableRoomsByRoomId(@RequestParam long roomId);
}
