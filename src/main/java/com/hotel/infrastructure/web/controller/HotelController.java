package com.hotel.infrastructure.web.controller;

import com.hotel.application.dto.CreateHotelRequest;
import com.hotel.application.dto.HotelDetailResponse;
import com.hotel.application.dto.HotelSummaryResponse;
import com.hotel.application.mapper.HotelMapper;
import com.hotel.domain.port.incoming.HotelServicePort;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
@Tag(name = "Hotel Management", description = "Создание, получение, обновление отелей")
public class HotelController {
    private final HotelServicePort hotelService;
    private final HotelMapper mapper;

    @GetMapping
    @Operation(summary = "Список всех отелей")
    public ResponseEntity<List<HotelSummaryResponse>> getAllHotels() {
        var hotels = hotelService.getAllHotels().stream()
                .map(mapper::toSummaryResponse)
                .toList();
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Детальный просмотр отеля")
    public ResponseEntity<HotelDetailResponse> getHotelById(@PathVariable Long id) {
        var hotel = hotelService.getHotelById(id)
                .orElseThrow(() -> new NoSuchElementException("Hotel not found with id: " + id));
        return ResponseEntity.ok(mapper.toDetailResponse(hotel));
    }

    @PostMapping
    @Operation(summary = "Создание нового отеля")
    public ResponseEntity<HotelSummaryResponse> createHotel(@Valid @RequestBody CreateHotelRequest request) {
        var hotel = mapper.toDomain(request);
        var created = hotelService.createHotel(hotel);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toSummaryResponse(created));
    }

    @PostMapping("/{id}/amenities")
    @Operation(summary = "Добавить удобства к отелю")
    public ResponseEntity<Void> addAmenities(@PathVariable Long id, @RequestBody Set<String> amenities) {
        hotelService.addAmenitiesToHotel(id, amenities);
        return ResponseEntity.ok().build();
    }
}
