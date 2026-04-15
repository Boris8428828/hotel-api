package com.hotel.application.mapper;

import com.hotel.application.dto.CreateHotelRequest;
import com.hotel.application.dto.HotelDetailResponse;
import com.hotel.application.dto.HotelSummaryResponse;
import com.hotel.domain.model.Address;
import com.hotel.domain.model.ArrivalTime;
import com.hotel.domain.model.ContactInfo;
import com.hotel.domain.model.Hotel;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Set;

@Component
public class HotelMapper {

    public Hotel toDomain(CreateHotelRequest request) {
        var address = new Address(
                request.address().houseNumber(),
                request.address().street(),
                request.address().city(),
                request.address().country(),
                request.address().postCode()
        );

        var contacts = new ContactInfo(
                request.contacts().phone(),
                request.contacts().email()
        );

        var arrivalTime = request.arrivalTime() != null && request.arrivalTime().checkIn() != null
                ? new ArrivalTime(
                LocalTime.parse(request.arrivalTime().checkIn()),
                LocalTime.parse(request.arrivalTime().checkOut())
        )
                : ArrivalTime.DEFAULT;

        return new Hotel(
                null,
                request.name(),
                request.description(),
                request.brand(),
                address,
                contacts,
                arrivalTime,
                Set.of()
        );
    }

    public HotelSummaryResponse toSummaryResponse(Hotel hotel) {
        var addressString = String.format("%s %s, %s, %s, %s",
                hotel.address().houseNumber(),
                hotel.address().street(),
                hotel.address().city(),
                hotel.address().country(),
                hotel.address().postCode()
        );

        return new HotelSummaryResponse(
                hotel.id(),
                hotel.name(),
                hotel.description(),
                addressString,
                hotel.contacts().phone()
        );
    }

    public HotelDetailResponse toDetailResponse(Hotel hotel) {
        return new HotelDetailResponse(
                hotel.id(),
                hotel.name(),
                hotel.description(),
                hotel.brand(),
                new HotelDetailResponse.AddressDto(
                        hotel.address().houseNumber(),
                        hotel.address().street(),
                        hotel.address().city(),
                        hotel.address().country(),
                        hotel.address().postCode()
                ),
                new HotelDetailResponse.ContactInfoDto(
                        hotel.contacts().phone(),
                        hotel.contacts().email()
                ),
                new HotelDetailResponse.ArrivalTimeDto(
                        hotel.arrivalTime().checkIn().toString(),
                        hotel.arrivalTime().checkOut().toString()
                ),
                hotel.amenities()
        );
    }
}