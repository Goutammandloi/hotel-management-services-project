package com.propertyservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyservice.entity.PropertyPhotosEntity;

@Repository
public interface PropertyPhotosRepository extends JpaRepository<PropertyPhotosEntity, Long> {

}
