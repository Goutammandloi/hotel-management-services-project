package com.propertyservice.service;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.middle.entity.EmailRequest;
import com.propertyservice.config.AwsS3Config;
import com.propertyservice.dto.APIResponse;
import com.propertyservice.dto.PropertyDto;
import com.propertyservice.dto.RoomAvailibilityDto;
import com.propertyservice.dto.RoomsDto;
import com.propertyservice.entity.AreaEntity;
import com.propertyservice.entity.CityEntity;
import com.propertyservice.entity.PropertyEntity;
import com.propertyservice.entity.PropertyPhotosEntity;
import com.propertyservice.entity.RoomAvailabilityEntity;
import com.propertyservice.entity.RoomsEntity;
import com.propertyservice.entity.StateEntity;
import com.propertyservice.repository.AreaRepository;
import com.propertyservice.repository.CityRepository;
import com.propertyservice.repository.PropertyPhotosRepository;
import com.propertyservice.repository.PropertyRepository;
import com.propertyservice.repository.RoomAvailabilityRepository;
import com.propertyservice.repository.RoomRepository;
import com.propertyservice.repository.StateRepository;

@Service
public class PropertyService {

    private final EmailProducer emailProducer;

    private final AwsS3Config awsS3Config;

		private PropertyRepository propertyRepository;
		
		private AreaRepository areaRepository;
		
		private CityRepository cityRepository;
		
		private StateRepository stateRepository;
		
		private PropertyPhotosRepository photoRepository;
		
		private S3Service s3Service;
		
		private RoomAvailabilityRepository roomAvailability;
		
		private RoomRepository roomRepository;
		
				
		public PropertyService(PropertyRepository propertyRepository, AreaRepository areaRepository,
				CityRepository cityRepository, StateRepository stateRepository,
				PropertyPhotosRepository photoRepository, S3Service s3Service ,RoomAvailabilityRepository roomAvailability 
				,RoomRepository roomRepository, AwsS3Config awsS3Config, EmailProducer emailProducer) {
	
			this.propertyRepository = propertyRepository;
			this.areaRepository = areaRepository;
			this.cityRepository = cityRepository;
			this.stateRepository = stateRepository;
			this.photoRepository = photoRepository;
			this.s3Service = s3Service;
			this.roomAvailability = roomAvailability;
			this.roomRepository = roomRepository;
			this.awsS3Config = awsS3Config;
			this.emailProducer = emailProducer;
		}

		
		//   for image s3 add this after dto ,MultipartFile[] files
		public PropertyDto addProperty(PropertyDto dto ) {
			AreaEntity area = areaRepository.findByName(dto.getArea());
		    if (area == null) {
		        area = new AreaEntity();
		        area.setName(dto.getArea());
		        area = areaRepository.save(area); // Save the new AreaEntity
		    }

		    CityEntity city = cityRepository.findByName(dto.getCity());
		    if (city == null) {
		        city = new CityEntity();
		        city.setName(dto.getCity());
		        city = cityRepository.save(city); // Save the new CityEntity
		    }
		    
		    StateEntity state = stateRepository.findByName(dto.getState());
		    if (state == null) {
		        state = new StateEntity();
		        state.setName(dto.getState());
		        state = stateRepository.save(state); // Save the new StateEntity
		    }
		    
			PropertyEntity property = new PropertyEntity();
			property.setName(dto.getName());
			property.setNumberOfBathrooms(dto.getNumberOfBathrooms());
			property.setNumberOfBeds(dto.getNumberOfBeds());
			property.setNumberOfRooms(dto.getNumberOfRooms());
			property.setNumberOfGuestAllowed(dto.getNumberOfGuestAllowed());
			property.setArea(area);
			property.setCity(city);
			property.setState(state);
			
		
// save room details
			
			 List<RoomsEntity> roomEntities = new ArrayList<>();
			
			for( RoomsDto roomDto : dto.getRooms()) {
				RoomsEntity rooms = new RoomsEntity();
				rooms.setProperty(property);
				rooms.setRoomType(roomDto.getRoomType());
				
				List<RoomAvailabilityEntity> availabilityEntities = new ArrayList<>();
				
				for(RoomAvailibilityDto roomAvailDto : roomDto.getAvailabilities()) {
					RoomAvailabilityEntity roomAvail = new RoomAvailabilityEntity();
					roomAvail.setAvailableCount(roomAvailDto.getAvailableCount());
					roomAvail.setAvailableDate(roomAvailDto.getAvailableDate());
					roomAvail.setPrice(roomAvailDto.getPrice());
					roomAvail.setRoom(rooms);
					
					availabilityEntities.add(roomAvail);
					
				}
				rooms.setAvailabilities(availabilityEntities); // <-- CRITICAL: Set the list of availabilities
		        roomEntities.add(rooms);
				
			}
			  property.setRooms(roomEntities); 
			  
			  PropertyEntity savedProperty = propertyRepository.save(property);
			  
			  
// Upload files to S3
//.......................for testing just data saving part comment the below code and remove ,MultipartFile[] files from method name 		  
//
//		    List<String> fileUrls = s3Service.uploadFiles(files);
//		
//		    
//		    for(String url : fileUrls) {
//		    	PropertyPhotosEntity photos = new PropertyPhotosEntity();
//			    photos.setUrl(url);
//			    photos.setProperty(savedProperty);
//			    photoRepository.save(photos);
//		    }
//		    		    
//		    dto.setUrl(fileUrls);
//			 
			  
			emailProducer.sendEmail(new EmailRequest(
					"yashmandloi16@gmail.com",
		    	    "Property added!",
		    	    "Your property has been successfully added."
					));  
			  
			return dto;
		}
		
		


// search property
		
		public APIResponse searchProperty(String city ,LocalDate date ) {
			List<PropertyEntity> properties = propertyRepository.searchProperty(city, date);
			APIResponse<List<PropertyEntity>> response = new APIResponse<>();
			response.setMessage("Search result ");	
			response.setStatus(200);
			response.setData(properties);
			return response;
		}
		
// implementing logic for booking an property 
		public APIResponse<PropertyDto> findPropertyById(long id){
			APIResponse<PropertyDto> response = new APIResponse<>();
			
			
			Optional<PropertyEntity> propEnt = propertyRepository.findById(id);
			
			if(propEnt.isPresent()) {
				PropertyEntity property = propEnt.get();
				PropertyDto dto = new PropertyDto();
			
				dto.setArea(property.getArea().getName());
				dto.setCity(property.getCity().getName());
				dto.setState(property.getState().getName());
				
				List<RoomsEntity> rooms = property.getRooms();
				List<RoomsDto> roomsDto= new ArrayList<>();
				
				for(RoomsEntity room : rooms ) {
					RoomsDto roomDto = new RoomsDto();
					BeanUtils.copyProperties(room, roomDto);
					roomsDto.add(roomDto);
					
//	I case you need room avalibility together 
//					List<RoomAvailabilityEntity> roomAvaEnt = room.getAvailabilities();
//					List<RoomAvailibilityDto> roomAvaDto = new ArrayList<>();
//					
//					for(RoomAvailabilityEntity roomAva : roomAvaEnt) {
//						RoomAvailibilityDto avaDto = new RoomAvailibilityDto();
//						BeanUtils.copyProperties(roomAva,avaDto);
//						roomAvaDto.add(avaDto);
//					}
//					roomDto.setAvailabilities(roomAvaDto);
//					roomsDto.add(roomDto);
				}
				dto.setRooms(roomsDto);
				BeanUtils.copyProperties(property, dto);
				response.setMessage("Maching Record");
				response.setStatus(200);
				response.setData(dto);
				return response;			
			}
            return null;
			}

// get room based on Property id 
		public RoomsEntity getRoomById(long id) {
			return roomRepository.findById(id).get();
		}

		public List<RoomsDto> getRoomByPropertyId(long propertyId) {
			List<RoomsEntity> roomsEntities = roomRepository.findByPropertyId(propertyId);
			
			return roomsEntities.stream()
		            .map(roomEntity -> {
		                RoomsDto roomsDto = new RoomsDto();
		                BeanUtils.copyProperties(roomEntity, roomsDto);

		                // Convert list of RoomAvailabilityEntity to list of RoomAvailibilityDto
		                List<RoomAvailibilityDto> availabilityDtos = roomEntity.getAvailabilities().stream()
		                        .map(availabilityEntity -> {
		                            RoomAvailibilityDto availabilityDto = new RoomAvailibilityDto();
		                            BeanUtils.copyProperties(availabilityEntity, availabilityDto);
		                            return availabilityDto;
		                        })
		                        .collect(Collectors.toList());

		                roomsDto.setAvailabilities(availabilityDtos);
		                return roomsDto;
		            })
		            .collect(Collectors.toList());
		}
			
//	Get avaliable rooms based on room Id 
		public List<RoomAvailibilityDto> getRoomAvailabilitiesByRoomId(long roomId) {
			List<RoomAvailabilityEntity> availabilities = roomAvailability.findByRoomId(roomId);

	       
	        return availabilities.stream()
	                .map(entity -> {
	                    RoomAvailibilityDto dto = new RoomAvailibilityDto();
	                    BeanUtils.copyProperties(entity, dto);
	                    return dto;
	                })
	                .collect(Collectors.toList());
		}
		
	
}
