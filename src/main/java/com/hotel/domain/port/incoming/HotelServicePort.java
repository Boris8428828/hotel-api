package com.hotel.domain.port.incoming;

import com.hotel.domain.model.Hotel;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public interface HotelServicePort {
    List<Hotel> getAllHotels();
    Optional<Hotel> getHotelById(Long id);
    Hotel createHotel(Hotel hotel);
    void addAmenitiesToHotel(Long id, Set<String> amenities);
    List<Hotel> searchHotels(Optional<String> name, Optional<String> brand,
                             Optional<String> city, Optional<String> country,
                             Optional<Set<String>> amenities);
    Map<String, Long> getHistogramByBrand();
    Map<String, Long> getHistogramByCity();
    Map<String, Long> getHistogramByCountry();
    Map<String, Long> getHistogramByAmenities();
}

