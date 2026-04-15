package com.hotel.domain.port.outcoming;

import com.hotel.domain.model.Hotel;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface HotelRepositoryPort {
    List<Hotel> findAll();
    Optional<Hotel> findById(Long id);
    Hotel save(Hotel hotel);
    boolean existsById(Long id);
    List<Hotel> findByCriteria(Map<String, Object> criteria);
    Map<String, Long> groupByBrand();
    Map<String, Long> groupByCity();
    Map<String, Long> groupByCountry();
    Map<String, Long> countByAmenities();
}
