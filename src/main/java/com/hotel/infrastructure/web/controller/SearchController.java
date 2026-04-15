package com.hotel.infrastructure.web.controller;


import com.hotel.application.dto.HotelSummaryResponse;
import com.hotel.application.mapper.HotelMapper;
import com.hotel.domain.port.incoming.HotelServicePort;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
@Tag(name = "Hotel Search", description = "Поиск отелей по различным критериям")
public class SearchController {
    private final HotelServicePort hotelService;
    private final HotelMapper mapper;

    @GetMapping
    @Operation(summary = "Поиск отелей по названию, бренду, городу, стране и удобствам")
    public ResponseEntity<List<HotelSummaryResponse>> searchHotels(
            @RequestParam Optional<String> name,
            @RequestParam Optional<String> brand,
            @RequestParam Optional<String> city,
            @RequestParam Optional<String> country,
            @RequestParam Optional<Set<String>> amenities) {

        var hotels = hotelService.searchHotels(name, brand, city, country, amenities)
                .stream()
                .map(mapper::toSummaryResponse)
                .toList();

        return ResponseEntity.ok(hotels);
    }
}
