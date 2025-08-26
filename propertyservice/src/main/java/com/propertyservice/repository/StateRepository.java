package com.propertyservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyservice.entity.StateEntity;
@Repository
public interface StateRepository extends JpaRepository<StateEntity, Long>  {
	StateEntity findByName(String name);
}