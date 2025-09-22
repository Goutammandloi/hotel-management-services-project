package com.propertyservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyservice.entity.RoomAvailabilityEntity;
import com.propertyservice.entity.RoomsEntity;


@Repository
public interface RoomRepository extends JpaRepository<RoomsEntity, Long> {
	
	public List<RoomsEntity> findByPropertyId(long propertyId);

}