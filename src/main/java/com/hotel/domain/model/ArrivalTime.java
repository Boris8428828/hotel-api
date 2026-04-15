package com.hotel.domain.model;

import java.time.LocalTime;

public record ArrivalTime(
        LocalTime checkIn,
        LocalTime checkOut
) {
    public static final ArrivalTime DEFAULT = new ArrivalTime(
            LocalTime.of(14, 0),
            LocalTime.of(12, 0));
}

