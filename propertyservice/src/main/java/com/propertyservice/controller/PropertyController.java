package com.propertyservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.propertyservice.dto.APIResponse;
import com.propertyservice.dto.PropertyDto;
import com.propertyservice.service.PropertyService;

@RestController
@RequestMapping("/api/v1/property")
public class PropertyController {

	private PropertyService propertyService ;

	public PropertyController(PropertyService propertyService) {
		this.propertyService = propertyService;
	}
	@PostMapping(
//			http://localhost:9091/api/v1/property/add-property
		    value = "/add-property",
		    consumes = MediaType.MULTIPART_FORM_DATA_VALUE,  // Ensures the endpoint accepts multipart/form-data
		    produces = MediaType.APPLICATION_JSON_VALUE
		)
		
	public ResponseEntity<APIResponse<PropertyDto>> addProperty(
			@RequestParam("property") String propertyJson,
			  @RequestParam("files") MultipartFile[] files) 
			{
		ObjectMapper objMapper = new ObjectMapper();
		PropertyDto dto = null ;
		
		try {
			dto = objMapper.readValue(propertyJson, PropertyDto.class);
			} catch (JsonProcessingException e) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		PropertyDto  propertydto = propertyService.addProperty(dto , files);
		
		APIResponse<PropertyDto> response = new APIResponse<>();
		response.setMessage("property added ");
		response.setStatus(201);		
		response.setData(propertydto);
		
		return new ResponseEntity<>(response , HttpStatus.CREATED);
	}
	
}
