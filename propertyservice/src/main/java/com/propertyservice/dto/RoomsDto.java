package com.propertyservice.dto;

import java.util.List;

public class RoomsDto {
	private long id;
	private String roomType;
	private List<RoomAvailibilityDto> availabilities;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getRoomType() {
		return roomType;
	}
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}
	public List<RoomAvailibilityDto> getAvailabilities() {
		return availabilities;
	}
	public void setAvailabilities(List<RoomAvailibilityDto> availabilities) {
		this.availabilities = availabilities;
	}
	
}
