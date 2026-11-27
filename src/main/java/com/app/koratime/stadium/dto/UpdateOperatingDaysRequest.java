package com.app.koratime.stadium.dto;

import java.time.DayOfWeek;
import java.util.Set;

public record UpdateOperatingDaysRequest(
        Set<DayOfWeek> operatingDays
) {
}
