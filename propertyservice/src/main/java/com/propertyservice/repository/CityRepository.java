package com.propertyservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyservice.entity.CityEntity;
@Repository
public interface CityRepository extends JpaRepository<CityEntity, Long>  {
	CityEntity findByName(String name);
}