package com.propertyservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyservice.entity.RoomAvailabilityEntity;
@Repository
public interface RoomAvailabilityRepository extends JpaRepository<RoomAvailabilityEntity, Long> {

	public List<RoomAvailabilityEntity> findByRoomId(long roomId);
}