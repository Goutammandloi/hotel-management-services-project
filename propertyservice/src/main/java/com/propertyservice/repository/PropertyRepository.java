package com.propertyservice.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.propertyservice.entity.PropertyEntity;
@Repository
public interface PropertyRepository extends JpaRepository<PropertyEntity, Long> {

    @Query("""
        SELECT DISTINCT p 
        FROM PropertyEntity p
        JOIN p.rooms r
        JOIN r.availabilities ra
        WHERE (
            LOWER(p.city.name) LIKE LOWER(CONCAT('%', :name, '%'))
            OR LOWER(p.area.name) LIKE LOWER(CONCAT('%', :name, '%'))
            OR LOWER(p.state.name) LIKE LOWER(CONCAT('%', :name, '%'))
        )
        AND ra.availableDate = :date
    """)
    List<PropertyEntity> searchProperty(@Param("name") String name,
                                        @Param("date") LocalDate date);
}

