package com.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.authservice.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>{

	UserEntity findByUsername(String username);
	UserEntity findByEmail(String email);
	boolean existsByUsername(String username);
	boolean existsByEmail(String email);
}
