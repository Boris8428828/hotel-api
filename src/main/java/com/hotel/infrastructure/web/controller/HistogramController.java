package com.hotel.infrastructure.web.controller;

import com.hotel.domain.port.incoming.HotelServicePort;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/histogram")
@RequiredArgsConstructor
@Tag(name = "Hotel Statistics", description = "Статистика и аналитика по отелям")
public class HistogramController {
    private final HotelServicePort hotelService;

    @GetMapping("/brand")
    @Operation(summary = "Возвращает количество отелей по названию")
    public ResponseEntity<Map<String, Long>> histogramByBrand() {
        return ResponseEntity.ok(hotelService.getHistogramByBrand());
    }

    @GetMapping("/city")
    @Operation(summary = "Возвращает количество отелей по городам")
    public ResponseEntity<Map<String, Long>> histogramByCity() {
        return ResponseEntity.ok(hotelService.getHistogramByCity());
    }

    @GetMapping("/country")
    @Operation(summary = "Возвращает количество отелей по странам")
    public ResponseEntity<Map<String, Long>> histogramByCountry() {
        return ResponseEntity.ok(hotelService.getHistogramByCountry());
    }

    @GetMapping("/amenities")
    @Operation(summary = "Возвращает количество отелей по удобствам")
    public ResponseEntity<Map<String, Long>> histogramByAmenities() {
        return ResponseEntity.ok(hotelService.getHistogramByAmenities());
    }
}
