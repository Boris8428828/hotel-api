package com.hotel.domain.model;

public record Address(
        String houseNumber,
        String street,
        String city,
        String country,
        String postCode
) {}
