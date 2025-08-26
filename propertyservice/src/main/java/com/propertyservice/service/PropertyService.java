package com.propertyservice.service;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.propertyservice.dto.PropertyDto;
import com.propertyservice.entity.AreaEntity;
import com.propertyservice.entity.CityEntity;
import com.propertyservice.entity.PropertyEntity;
import com.propertyservice.entity.StateEntity;
import com.propertyservice.repository.AreaRepository;
import com.propertyservice.repository.CityRepository;
import com.propertyservice.repository.PropertyRepository;
import com.propertyservice.repository.StateRepository;

@Service
public class PropertyService {

		private PropertyRepository propertyRepository;
		
		private AreaRepository areaRepository;
		
		private CityRepository cityRepository;
		
		private StateRepository stateRepository;
		
		
		private S3Service s3Service;

		public PropertyService( PropertyRepository propertyRepository,
				AreaRepository areaRepository, CityRepository cityRepository, StateRepository stateRepository) {
			
			this.propertyRepository = propertyRepository;
			this.areaRepository = areaRepository;
			this.cityRepository = cityRepository;
			this.stateRepository = stateRepository;
		}
		
		public PropertyDto addProperty(PropertyDto dto ,MultipartFile[] files) {
		AreaEntity area = areaRepository.findByName(dto.getArea());
		CityEntity city = cityRepository.findByName(dto.getCity());
			StateEntity state = stateRepository.findByName(dto.getState());
			
			PropertyEntity property = new PropertyEntity();
			property.setName(dto.getName());
			property.setNumberOfBathrooms(dto.getNumberOfBathrooms());
			property.setNumberOfBeds(dto.getNumberOfBeds());
			property.setNumberOfRooms(dto.getNumberOfRooms());
			property.setNumberOfGuestAllowed(dto.getNumberOfGuestAllowed());
			property.setArea(area);
			property.setCity(city);
			property.setState(state);
			
			PropertyEntity saveproperty = propertyRepository.save(property);
			
			 // Upload files to S3
		    List<String> fileUrls = s3Service.uploadFiles(files);

		    // Optionally store file URLs in database or DTO
		    dto.setImageUrls(fileUrls); // Ensure PropertyDto has `List<String> imageUrls;`
		    
			 
			return dto;
		}
		
		
	
}
