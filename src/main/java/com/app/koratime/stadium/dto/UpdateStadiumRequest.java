package com.app.koratime.stadium.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.Set;

public record UpdateStadiumRequest(

        @NotBlank(message = "Stadium name cannot be blank")
        @Size(max = 50, message = "Stadium name cannot exceed 50 characters")
        String name,

        @Size(max = 200, message = "Description cannot exceed 200 characters")
        String description,

        @DecimalMin(value = "0.01", message = "Price must be greater than 0")
        BigDecimal pricePerHour,

        @Min(value = 0, message = "Opening hour must be between 0 and 23")
        @Max(value = 23, message = "Opening hour must be between 0 and 23")
        Integer openingHour,

        @Min(value = 1, message = "Closing hour must be between 1 and 24")
        @Max(value = 24, message = "Closing hour must be between 1 and 24")
        Integer closingHour,

        @Size(max = 11, message = "Phone number cannot exceed 11 characters")
        String phone,

        @DecimalMin(value = "-90.0")
        @DecimalMax(value = "90.0")
        Double latitude,

        @DecimalMin(value = "-180.0")
        @DecimalMax(value = "180.0")
        Double longitude,

        @Size(max = 500)
        String address,

        @Size(max = 100)
        String city,

        Set<DayOfWeek> operatingDays,

        @Min(value = 0, message = "Cancellation hours must be between 0 and 48")
        @Max(value = 48, message = "Cancellation hours must be between 0 and 48")
        Integer cancellationWindowHours,

        Boolean cancellationPenaltyEnabled

) {
}