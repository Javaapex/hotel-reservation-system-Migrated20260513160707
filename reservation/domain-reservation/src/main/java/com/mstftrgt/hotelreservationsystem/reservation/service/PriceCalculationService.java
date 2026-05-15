package com.mstftrgt.hotelreservationsystem.reservation.service;

import com.mstftrgt.hotelreservationsystem.reservation.model.StayDate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PriceCalculationService {

    public BigDecimal calculateTotalPrice(BigDecimal priceForNight, StayDate stayDate) {
        Objects.requireNonNull(stayDate, "stayDate cannot be null");
        Objects.requireNonNull(priceForNight, "priceForNight cannot be null");
        return priceForNight.multiply(BigDecimal.valueOf(stayDate.getCheckInDate().until(stayDate.getCheckOutDate()).getDays()));
    }
}
