package com.hotel.domain.service;


import com.hotel.domain.model.Hotel;
import com.hotel.domain.port.incoming.HotelServicePort;
import com.hotel.domain.port.outcoming.HotelRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class HotelDomainService implements HotelServicePort {
    private final HotelRepositoryPort hotelRepository;

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public Optional<Hotel> getHotelById(Long id) {
        return hotelRepository.findById(id);
    }

    @Override
    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    @Override
    public void addAmenitiesToHotel(Long id, Set<String> amenities) {
        var hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Отель не найден id:" + id));

        var updatedHotel = hotel.withAmenities(amenities);
        hotelRepository.save(updatedHotel);
    }

    @Override
    public List<Hotel> searchHotels(Optional<String> name, Optional<String> brand,
                                    Optional<String> city, Optional<String> country,
                                    Optional<Set<String>> amenities) {
        var criteria = new HashMap<String, Object>();
        name.ifPresent(n -> criteria.put("name", n.toLowerCase()));
        brand.ifPresent(b -> criteria.put("brand", b.toLowerCase()));
        city.ifPresent(c -> criteria.put("city", c.toLowerCase()));
        country.ifPresent(c -> criteria.put("country", c.toLowerCase()));
        amenities.ifPresent(a -> criteria.put("amenities", a));

        return hotelRepository.findByCriteria(criteria);
    }

    @Override
    public Map<String, Long> getHistogramByBrand() {
        return hotelRepository.groupByBrand();
    }

    @Override
    public Map<String, Long> getHistogramByCity() {
        return hotelRepository.groupByCity();
    }

    @Override
    public Map<String, Long> getHistogramByCountry() {
        return hotelRepository.groupByCountry();
    }

    @Override
    public Map<String, Long> getHistogramByAmenities() {
        return hotelRepository.countByAmenities();
    }
}
