package com.propertyservice.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.propertyservice.dto.APIResponse;
import com.propertyservice.dto.PropertyDto;
import com.propertyservice.dto.RoomAvailibilityDto;
import com.propertyservice.dto.RoomsDto;
import com.propertyservice.entity.RoomsEntity;
import com.propertyservice.service.PropertyService;

@RestController
@RequestMapping("/api/v1/property")
public class PropertyController {

	private PropertyService propertyService ;
	
 

	public PropertyController(PropertyService propertyService ) {
		this.propertyService = propertyService;
		
	}
//	
//	@PostMapping(
//		    value = "/add-property",
//		    consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
//		    produces = MediaType.APPLICATION_JSON_VALUE
//		)
//		public ResponseEntity<APIResponse<PropertyDto>> addProperty(
//		        @RequestPart("property") String propertyJson,
//		        @RequestPart("files") MultipartFile[] files) {
//
//		    ObjectMapper objMapper = new ObjectMapper();
//		    objMapper.registerModule(new JavaTimeModule()); // ✅ Enables LocalDate support
//		    PropertyDto dto = null;
//
//		    System.out.println("Received JSON: " + propertyJson);
//
//		    try {
//		        dto = objMapper.readValue(propertyJson, PropertyDto.class);
//		    } catch (JsonProcessingException e) {
//		        System.out.println("JSON parsing error: " + e.getMessage());
//		        e.printStackTrace();
//
//		        APIResponse<PropertyDto> errorResponse = new APIResponse<>();
//		        errorResponse.setStatus(400);
//		        errorResponse.setMessage("Invalid property JSON");
//		        errorResponse.setData(null);
//
//		        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse); // ✅ Early return
//		    }
//
//		
//		    PropertyDto propertydto = propertyService.addProperty(dto, files);
//
//		    APIResponse<PropertyDto> response = new APIResponse<>();
//		    response.setMessage("property added");
//		    response.setStatus(201);
//		    response.setData(propertydto);
//
//		    return new ResponseEntity<>(response, HttpStatus.CREATED);
//		}
	
//	.............For testing without image upload ...................................
//
	@PostMapping(
		    value = "/add-property",
		    consumes = MediaType.APPLICATION_JSON_VALUE,
		    produces = MediaType.APPLICATION_JSON_VALUE
		)
		public ResponseEntity<APIResponse<PropertyDto>> addProperty(@RequestBody PropertyDto dto) {
		    PropertyDto propertydto = propertyService.addProperty(dto);

		    APIResponse<PropertyDto> response = new APIResponse<>();
		    response.setMessage("property added ");
		    response.setStatus(201);
		    response.setData(propertydto);

		    return new ResponseEntity<>(response, HttpStatus.CREATED);
		}
//.......................................................................................................
	
	
// search featurehttp://localhost:9091/api/v1/property/search-property?name=Manali&date=2025-11-09
	@GetMapping("/search-property")
	public APIResponse searchProperty(
	        @RequestParam String name,
	        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
	    return propertyService.searchProperty(name, date);
	}
	
	
// http://localhost:9091/api/v1/property/property-id?id=1
	@GetMapping("/property-id")
	public APIResponse<PropertyDto> getPropertyById(@RequestParam Long id){
		APIResponse<PropertyDto> response = propertyService.findPropertyById(id);
		return response;
	}
	
//	http://localhost:9091/api/v1/property/room-id?propertyId=4
	
	 @GetMapping("/room-id")
		public APIResponse<RoomsEntity> getRoomTypeById(@RequestParam long id){
			RoomsEntity room = propertyService.getRoomById(id);
			
			APIResponse<RoomsEntity> response = new APIResponse<>();
		    response.setMessage("Total rooms");
		    response.setStatus(200);
		    response.setData(room);
		    return response;
	 }
	 
//		http://localhost:9091/api/v1/property/roomby-property-id?propertyId=4
	 @GetMapping("/roomby-property-id")
	    public APIResponse<List<RoomsDto>> getRoomTypeByPropertyId(@RequestParam long propertyId) {
	        List<RoomsDto> room = propertyService.getRoomByPropertyId(propertyId);

	        

	        APIResponse<List<RoomsDto>> response = new APIResponse<>();
	        response.setMessage("Total rooms");
	        response.setStatus(200);
	        response.setData(room);
	        return response;
	    }
	

// http://localhost:9091/api/v1/property/room-available-room-id?roomId=3	 
	 @GetMapping("/room-available-room-id")
	    public APIResponse<List<RoomAvailibilityDto>> getAvailableRoomsByRoomId(@RequestParam long roomId) {
		 List<RoomAvailibilityDto> availableRooms = propertyService.getRoomAvailabilitiesByRoomId(roomId);

	        APIResponse<List<RoomAvailibilityDto>> response = new APIResponse<>();
	        response.setMessage("Avaliable rooms");
	        response.setStatus(200);
	        response.setData(availableRooms);
	        return response;
	    }
	 
}