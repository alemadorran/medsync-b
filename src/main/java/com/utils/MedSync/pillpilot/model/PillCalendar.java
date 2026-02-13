package com.utils.MedSync.pillpilot.model;

import com.utils.MedSync.pillpilot.model.enums.DayOfWeek;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record PillCalendar(
        int intakeNumber,
        DayOfWeek dayOfWeek,
        LocalDate date,
        LocalDateTime time
) {}


