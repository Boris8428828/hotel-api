package com.hotel.infrastructure.persistence.mapper;

import com.hotel.domain.model.ArrivalTime;
import com.hotel.domain.model.Hotel;
import com.hotel.infrastructure.persistence.entity.HotelEntity;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Set;

@Component
public class HotelPersistenceMapper {

    public HotelEntity toEntity(Hotel domain) {
        if (domain == null) {
            return null;
        }

        var entity = new HotelEntity();
        entity.setId(domain.id());
        entity.setName(domain.name());
        entity.setDescription(domain.description());
        entity.setBrand(domain.brand());

        if (domain.address() != null) {
            var addressEmbeddable = HotelEntity.AddressEmbeddable.builder()
                    .houseNumber(domain.address().houseNumber())
                    .street(domain.address().street())
                    .city(domain.address().city())
                    .country(domain.address().country())
                    .postCode(domain.address().postCode())
                    .build();
            entity.setAddress(addressEmbeddable);
        }

        if (domain.contacts() != null) {
            var contactsEmbeddable = HotelEntity.ContactInfoEmbeddable.builder()
                    .phone(domain.contacts().phone())
                    .email(domain.contacts().email())
                    .build();
            entity.setContacts(contactsEmbeddable);
        }

        if (domain.arrivalTime() != null) {
            var arrivalTimeEmbeddable = HotelEntity.ArrivalTimeEmbeddable.builder()
                    .checkIn(domain.arrivalTime().checkIn().toString())
                    .checkOut(domain.arrivalTime().checkOut().toString())
                    .build();
            entity.setArrivalTime(arrivalTimeEmbeddable);
        }

        if (domain.amenities() != null) {
            entity.setAmenities(new java.util.HashSet<>(domain.amenities()));
        }

        return entity;
    }

    public Hotel toDomain(HotelEntity entity) {
        if (entity == null) {
            return null;
        }

        var address = entity.getAddress() != null
                ? new com.hotel.domain.model.Address(
                entity.getAddress().getHouseNumber(),
                entity.getAddress().getStreet(),
                entity.getAddress().getCity(),
                entity.getAddress().getCountry(),
                entity.getAddress().getPostCode()
        )
                : null;

        var contacts = entity.getContacts() != null
                ? new com.hotel.domain.model.ContactInfo(
                entity.getContacts().getPhone(),
                entity.getContacts().getEmail()
        )
                : null;

        var arrivalTime = (entity.getArrivalTime() != null && entity.getArrivalTime().getCheckIn() != null)
                ? new ArrivalTime(
                LocalTime.parse(entity.getArrivalTime().getCheckIn()),
                LocalTime.parse(entity.getArrivalTime().getCheckOut())
        )
                : ArrivalTime.DEFAULT;

        Set<String> amenities = Set.of();
        if (entity.getAmenities() != null && !entity.getAmenities().isEmpty()) {
            amenities = Set.copyOf(entity.getAmenities());
        }

        return new Hotel(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getBrand(),
                address,
                contacts,
                arrivalTime,
                amenities
        );
    }
}