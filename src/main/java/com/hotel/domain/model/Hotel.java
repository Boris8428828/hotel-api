package com.hotel.domain.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public record Hotel(
        Long id,
        String name,
        String description,
        String brand,
        Address address,
        ContactInfo contacts,
        ArrivalTime arrivalTime,
        Set<String> amenities
) {
    public Hotel {
        Objects.requireNonNull(name, "Hotel name is required");
        Objects.requireNonNull(address, "Address is required");
        Objects.requireNonNull(contacts, "Contact information is required");
        amenities = amenities != null ? Set.copyOf(amenities) : Set.of();
    }

    public Hotel withAmenities(Set<String> newAmenities) {
        var mergedAmenities = new HashSet<>(amenities);
        mergedAmenities.addAll(newAmenities);
        return new Hotel(id, name, description, brand, address, contacts, arrivalTime, mergedAmenities);
    }
}
