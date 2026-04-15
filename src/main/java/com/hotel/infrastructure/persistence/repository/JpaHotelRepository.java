package com.hotel.infrastructure.persistence.repository;

import com.hotel.infrastructure.persistence.entity.HotelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaHotelRepository extends JpaRepository<HotelEntity, Long> {
}
