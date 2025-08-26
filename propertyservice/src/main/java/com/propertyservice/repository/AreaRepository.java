package com.propertyservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyservice.entity.AreaEntity;
@Repository
public interface AreaRepository extends JpaRepository<AreaEntity, Long>  {
	
	AreaEntity findByName(String name);

}
