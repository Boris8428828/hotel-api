package com.hotel.application.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateHotelRequest(
    @NotBlank(message = "name обязательное")
    String name,

    String description,

    String brand,

    @NotNull(message = "required")
    @Valid
    AddressRequest address,

    @NotNull(message = "required")
    @Valid
    ContactInfoRequest contacts,

    @Valid
    ArrivalTimeRequest arrivalTime
) {
    public record AddressRequest(
        @NotBlank String houseNumber,
        @NotBlank String street,
        @NotBlank String city,
        @NotBlank String country,
        @NotBlank String postCode
    ) {}

    public record ContactInfoRequest(
        @NotBlank String phone,
        @Email String email
    ) {}

    public record ArrivalTimeRequest(
        @Pattern(regexp = "([01]?[0-9]|2[0-3]):[0-5][0-9]") String checkIn,
        @Pattern(regexp = "([01]?[0-9]|2[0-3]):[0-5][0-9]") String checkOut
    ) {}
}