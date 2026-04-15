package com.hotel.application.dto;

import com.hotel.domain.model.Address;
import com.hotel.domain.model.ArrivalTime;
import com.hotel.domain.model.ContactInfo;

import java.util.Set;

public record HotelDetailResponse(
        Long id,
        String name,
        String description,
        String brand,
        AddressDto address,
        ContactInfoDto contacts,
        ArrivalTimeDto arrivalTime,
        Set<String> amenities
) {
    public record AddressDto(String houseNumber, String street, String city,
                             String country, String postCode) {
        public static AddressDto from(Address address) {
            return new AddressDto(address.houseNumber(), address.street(),
                    address.city(), address.country(), address.postCode());
        }
    }

    public record ContactInfoDto(String phone, String email) {
        public static ContactInfoDto from(ContactInfo contacts) {
            return new ContactInfoDto(contacts.phone(), contacts.email());
        }
    }

    public record ArrivalTimeDto(String checkIn, String checkOut) {
        public static ArrivalTimeDto from(ArrivalTime arrivalTime) {
            return new ArrivalTimeDto(
                    arrivalTime.checkIn().toString(),
                    arrivalTime.checkOut().toString()
            );
        }
    }
}